import { describe, it, expect, vi, beforeEach, afterEach } from 'vitest'
import { mount } from '@vue/test-utils'
import SearchBar from '@/components/SearchBar.vue'

describe('SearchBar 组件测试', () => {
  let wrapper

  beforeEach(() => {
    wrapper = mount(SearchBar, {
      attachTo: document.body,
    })
  })

  afterEach(() => {
    wrapper.unmount()
  })

  describe('基础渲染测试', () => {
    it('应该正确渲染搜索输入框', () => {
      expect(wrapper.find('.search-input').exists()).toBe(true)
    })

    it('应该正确渲染搜索按钮', () => {
      expect(wrapper.find('.search-btn').exists()).toBe(true)
    })

    it('应该显示默认占位符文本', () => {
      expect(wrapper.find('.search-input').attributes('placeholder')).toBe(
        '搜索花卉名称、养护知识...'
      )
    })

    it('应该接受自定义占位符', async () => {
      await wrapper.setProps({ placeholder: '自定义占位符' })
      expect(wrapper.find('.search-input').attributes('placeholder')).toBe('自定义占位符')
    })
  })

  describe('输入功能测试', () => {
    it('应该正确绑定输入值', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      expect(input.element.value).toBe('玫瑰')
    })

    it('输入时应该触发input事件', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      expect(wrapper.emitted('input')).toBeTruthy()
      expect(wrapper.emitted('input')[0]).toEqual(['玫瑰'])
    })

    it('输入时应该更新modelValue', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      expect(wrapper.emitted('update:modelValue')).toBeTruthy()
      expect(wrapper.emitted('update:modelValue')[0]).toEqual(['玫瑰'])
    })
  })

  describe('搜索功能测试', () => {
    it('点击搜索按钮应该触发search事件', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await wrapper.find('.search-btn').trigger('click')
      expect(wrapper.emitted('search')).toBeTruthy()
      expect(wrapper.emitted('search')[0]).toEqual(['玫瑰'])
    })

    it('按Enter键应该触发search事件', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await input.trigger('keyup.enter')
      expect(wrapper.emitted('search')).toBeTruthy()
    })

    it('空输入不应该触发search事件', async () => {
      await wrapper.find('.search-btn').trigger('click')
      expect(wrapper.emitted('search')).toBeFalsy()
    })

    it('只有空格的输入不应该触发search事件', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('   ')
      await wrapper.find('.search-btn').trigger('click')
      expect(wrapper.emitted('search')).toBeFalsy()
    })
  })

  describe('清除功能测试', () => {
    it('有输入时应该显示清除按钮', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      expect(wrapper.find('.clear-btn').exists()).toBe(true)
    })

    it('无输入时不应该显示清除按钮', () => {
      expect(wrapper.find('.clear-btn').exists()).toBe(false)
    })

    it('点击清除按钮应该清空输入', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await wrapper.find('.clear-btn').trigger('click')
      expect(input.element.value).toBe('')
    })

    it('清除后应该触发update:modelValue事件', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await wrapper.find('.clear-btn').trigger('click')
      expect(wrapper.emitted('update:modelValue')).toBeTruthy()
    })
  })

  describe('焦点状态测试', () => {
    it('获得焦点时应该添加is-focused类', async () => {
      const input = wrapper.find('.search-input')
      await input.trigger('focus')
      expect(wrapper.find('.search-bar').classes()).toContain('is-focused')
    })

    it('失去焦点时应该移除is-focused类', async () => {
      const input = wrapper.find('.search-input')
      await input.trigger('focus')
      await input.trigger('blur')
      // 需要等待setTimeout执行
      await new Promise(resolve => setTimeout(resolve, 300))
      expect(wrapper.find('.search-bar').classes()).not.toContain('is-focused')
    })
  })

  describe('搜索建议测试', () => {
    it('输入时应该显示搜索建议', async () => {
      await wrapper.setProps({ showSuggestions: true })
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await input.trigger('focus')
      expect(wrapper.find('.search-suggestions').exists()).toBe(true)
    })

    it('点击建议项应该触发搜索', async () => {
      await wrapper.setProps({ showSuggestions: true })
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await input.trigger('focus')
      const suggestion = wrapper.find('.suggestion-item')
      await suggestion.trigger('click')
      expect(wrapper.emitted('search')).toBeTruthy()
    })

    it('可以禁用搜索建议', async () => {
      await wrapper.setProps({ showSuggestions: false })
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      expect(wrapper.find('.search-suggestions').exists()).toBe(false)
    })
  })

  describe('热门搜索测试', () => {
    it('获得焦点且无输入时应该显示热门搜索', async () => {
      await wrapper.setProps({ showHotSearch: true })
      const input = wrapper.find('.search-input')
      await input.trigger('focus')
      expect(wrapper.find('.hot-search').exists()).toBe(true)
    })

    it('点击热门标签应该触发搜索', async () => {
      await wrapper.setProps({ showHotSearch: true })
      const input = wrapper.find('.search-input')
      await input.trigger('focus')
      const hotTag = wrapper.find('.hot-tag')
      await hotTag.trigger('click')
      expect(wrapper.emitted('search')).toBeTruthy()
    })

    it('可以禁用热门搜索', async () => {
      await wrapper.setProps({ showHotSearch: false })
      const input = wrapper.find('.search-input')
      await input.trigger('focus')
      expect(wrapper.find('.hot-search').exists()).toBe(false)
    })
  })

  describe('搜索历史测试', () => {
    it('有历史记录时应该显示搜索历史', async () => {
      // 模拟localStorage有历史记录
      localStorage.getItem.mockReturnValue(JSON.stringify(['玫瑰', '百合']))
      const historyWrapper = mount(SearchBar)
      const input = historyWrapper.find('.search-input')
      await input.trigger('focus')
      expect(historyWrapper.find('.search-history').exists()).toBe(true)
    })

    it('点击历史项应该触发搜索', async () => {
      localStorage.getItem.mockReturnValue(JSON.stringify(['玫瑰']))
      const historyWrapper = mount(SearchBar)
      const input = historyWrapper.find('.search-input')
      await input.trigger('focus')
      const historyItem = historyWrapper.find('.history-item')
      await historyItem.trigger('click')
      expect(historyWrapper.emitted('search')).toBeTruthy()
    })

    it('点击清空历史应该清除所有历史', async () => {
      localStorage.getItem.mockReturnValue(JSON.stringify(['玫瑰']))
      const historyWrapper = mount(SearchBar)
      const input = historyWrapper.find('.search-input')
      await input.trigger('focus')
      await historyWrapper.find('.clear-history-btn').trigger('click')
      expect(localStorage.removeItem).toHaveBeenCalledWith('searchHistory')
    })

    it('可以禁用搜索历史', async () => {
      await wrapper.setProps({ showHistory: false })
      const input = wrapper.find('.search-input')
      await input.trigger('focus')
      expect(wrapper.find('.search-history').exists()).toBe(false)
    })
  })

  describe('Props验证测试', () => {
    it('modelValue默认值应该为空字符串', () => {
      expect(wrapper.props('modelValue')).toBe('')
    })

    it('showSuggestions默认值应该为true', () => {
      expect(wrapper.props('showSuggestions')).toBe(true)
    })

    it('showHotSearch默认值应该为true', () => {
      expect(wrapper.props('showHotSearch')).toBe(true)
    })

    it('showHistory默认值应该为true', () => {
      expect(wrapper.props('showHistory')).toBe(true)
    })

    it('maxHistory默认值应该为10', () => {
      expect(wrapper.props('maxHistory')).toBe(10)
    })
  })

  describe('v-model双向绑定测试', () => {
    it('应该响应外部modelValue变化', async () => {
      await wrapper.setProps({ modelValue: '百合' })
      const input = wrapper.find('.search-input')
      expect(input.element.value).toBe('百合')
    })
  })

  describe('文本高亮测试', () => {
    it('搜索建议中应该高亮匹配文本', async () => {
      await wrapper.setProps({ showSuggestions: true })
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      await input.trigger('focus')
      const suggestionText = wrapper.find('.suggestion-text')
      expect(suggestionText.html()).toContain('highlight')
    })
  })

  describe('边界情况测试', () => {
    it('连续快速输入应该正常工作', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫')
      await input.setValue('玫瑰')
      await input.setValue('玫瑰花')
      expect(input.element.value).toBe('玫瑰花')
    })

    it('特殊字符输入应该正常工作', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰&百合')
      expect(input.element.value).toBe('玫瑰&百合')
    })

    it('长文本输入应该正常工作', async () => {
      const longText = '这是一个非常长的搜索关键词用于测试组件对长文本的处理能力'
      const input = wrapper.find('.search-input')
      await input.setValue(longText)
      expect(input.element.value).toBe(longText)
    })
  })

  describe('可访问性测试', () => {
    it('清除按钮应该有正确的aria-label', async () => {
      const input = wrapper.find('.search-input')
      await input.setValue('玫瑰')
      expect(wrapper.find('.clear-btn').attributes('aria-label')).toBe('清除')
    })

    it('搜索按钮应该有正确的aria-label', () => {
      expect(wrapper.find('.search-btn').attributes('aria-label')).toBe('搜索')
    })
  })
})
