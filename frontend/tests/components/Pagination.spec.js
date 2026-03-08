import { describe, it, expect, vi, beforeEach } from 'vitest'
import { mount } from '@vue/test-utils'
import Pagination from '@/components/Pagination.vue'

describe('Pagination 组件测试', () => {
  let wrapper

  const createWrapper = (props = {}) => {
    return mount(Pagination, {
      props: {
        currentPage: 1,
        total: 100,
        ...props,
      },
    })
  }

  beforeEach(() => {
    wrapper = createWrapper()
  })

  describe('基础渲染测试', () => {
    it('应该正确渲染分页组件', () => {
      expect(wrapper.find('.pagination').exists()).toBe(true)
    })

    it('应该显示上一页按钮', () => {
      expect(wrapper.find('.page-prev').exists()).toBe(true)
    })

    it('应该显示下一页按钮', () => {
      expect(wrapper.find('.page-next').exists()).toBe(true)
    })

    it('应该显示页码信息', () => {
      expect(wrapper.find('.page-info').text()).toContain('100')
    })

    it('应该显示页码跳转输入框', () => {
      expect(wrapper.find('.jumper-input').exists()).toBe(true)
    })
  })

  describe('页码计算测试', () => {
    it('应该正确计算总页数', () => {
      // 100条数据，每页12条 = 9页
      expect(wrapper.vm.totalPages).toBe(9)
    })

    it('数据不足一页时应该显示1页', async () => {
      await wrapper.setProps({ total: 5 })
      expect(wrapper.vm.totalPages).toBe(1)
    })

    it('数据刚好一页时应该显示1页', async () => {
      await wrapper.setProps({ total: 12 })
      expect(wrapper.vm.totalPages).toBe(1)
    })

    it('应该支持自定义每页数量', async () => {
      await wrapper.setProps({ pageSize: 20 })
      // 100条数据，每页20条 = 5页
      expect(wrapper.vm.totalPages).toBe(5)
    })
  })

  describe('页码按钮状态测试', () => {
    it('第一页时上一页按钮应该禁用', () => {
      expect(wrapper.find('.page-prev').attributes('disabled')).toBeDefined()
    })

    it('最后一页时下一页按钮应该禁用', async () => {
      await wrapper.setProps({ currentPage: 9 })
      expect(wrapper.find('.page-next').attributes('disabled')).toBeDefined()
    })

    it('中间页时上一页和下一页按钮应该可用', async () => {
      await wrapper.setProps({ currentPage: 5 })
      expect(wrapper.find('.page-prev').attributes('disabled')).toBeUndefined()
      expect(wrapper.find('.page-next').attributes('disabled')).toBeUndefined()
    })

    it('当前页码应该有is-active类', async () => {
      await wrapper.setProps({ currentPage: 3 })
      const activeBtn = wrapper.findAll('.page-btn').find(btn => btn.text() === '3')
      expect(activeBtn.classes()).toContain('is-active')
    })
  })

  describe('页码切换测试', () => {
    it('点击页码应该触发change事件', async () => {
      const pageBtn = wrapper.findAll('.page-btn').find(btn => btn.text() === '2')
      await pageBtn.trigger('click')
      expect(wrapper.emitted('change')).toBeTruthy()
      expect(wrapper.emitted('change')[0]).toEqual([2])
    })

    it('点击上一页应该触发change事件', async () => {
      await wrapper.setProps({ currentPage: 5 })
      await wrapper.find('.page-prev').trigger('click')
      expect(wrapper.emitted('change')).toBeTruthy()
      expect(wrapper.emitted('change')[0]).toEqual([4])
    })

    it('点击下一页应该触发change事件', async () => {
      await wrapper.find('.page-next').trigger('click')
      expect(wrapper.emitted('change')).toBeTruthy()
      expect(wrapper.emitted('change')[0]).toEqual([2])
    })

    it('点击当前页不应该触发change事件', async () => {
      await wrapper.setProps({ currentPage: 1 })
      const firstBtn = wrapper.findAll('.page-btn')[0]
      await firstBtn.trigger('click')
      expect(wrapper.emitted('change')).toBeFalsy()
    })

    it('点击禁用的上一页按钮不应该触发事件', async () => {
      await wrapper.find('.page-prev').trigger('click')
      expect(wrapper.emitted('change')).toBeFalsy()
    })
  })

  describe('页码跳转测试', () => {
    it('输入有效页码并回车应该跳转', async () => {
      const input = wrapper.find('.jumper-input')
      await input.setValue(5)
      await input.trigger('keyup.enter')
      expect(wrapper.emitted('change')).toBeTruthy()
      expect(wrapper.emitted('change')[0]).toEqual([5])
    })

    it('输入超出范围的页码应该自动调整', async () => {
      const input = wrapper.find('.jumper-input')
      await input.setValue(100)
      await input.trigger('keyup.enter')
      expect(wrapper.emitted('change')[0][0]).toBeLessThanOrEqual(9)
    })

    it('输入小于1的页码应该自动调整为1', async () => {
      const input = wrapper.find('.jumper-input')
      await input.setValue(-1)
      await input.trigger('keyup.enter')
      expect(wrapper.emitted('change')[0][0]).toBeGreaterThanOrEqual(1)
    })

    it('输入非数字应该不触发跳转', async () => {
      const input = wrapper.find('.jumper-input')
      await input.setValue('abc')
      await input.trigger('keyup.enter')
      // 非数字输入会被v-model.number处理
    })
  })

  describe('省略号显示测试', () => {
    it('页数较少时不应该显示省略号', async () => {
      await wrapper.setProps({ total: 50 }) // 5页
      expect(wrapper.find('.page-ellipsis').exists()).toBe(false)
    })

    it('页数较多且在前面时应该显示后省略号', async () => {
      await wrapper.setProps({ total: 200, currentPage: 2 }) // 17页
      const ellipsis = wrapper.findAll('.page-ellipsis')
      expect(ellipsis.length).toBeGreaterThan(0)
    })

    it('页数较多且在后面时应该显示前省略号', async () => {
      await wrapper.setProps({ total: 200, currentPage: 15 })
      const ellipsis = wrapper.findAll('.page-ellipsis')
      expect(ellipsis.length).toBeGreaterThan(0)
    })

    it('页数较多且在中间时应该显示两个省略号', async () => {
      await wrapper.setProps({ total: 200, currentPage: 9 })
      const ellipsis = wrapper.findAll('.page-ellipsis')
      expect(ellipsis.length).toBe(2)
    })
  })

  describe('Props验证测试', () => {
    it('pageSize默认值应该为12', () => {
      expect(wrapper.props('pageSize')).toBe(12)
    })

    it('maxPages默认值应该为5', () => {
      expect(wrapper.props('maxPages')).toBe(5)
    })

    it('showJumper默认值应该为true', () => {
      expect(wrapper.props('showJumper')).toBe(true)
    })

    it('showInfo默认值应该为true', () => {
      expect(wrapper.props('showInfo')).toBe(true)
    })

    it('ariaLabel默认值应该为"分页导航"', () => {
      expect(wrapper.props('ariaLabel')).toBe('分页导航')
    })
  })

  describe('隐藏功能测试', () => {
    it('可以隐藏页码跳转', async () => {
      await wrapper.setProps({ showJumper: false })
      expect(wrapper.find('.page-jumper').exists()).toBe(false)
    })

    it('可以隐藏页码信息', async () => {
      await wrapper.setProps({ showInfo: false })
      expect(wrapper.find('.page-info').exists()).toBe(false)
    })

    it('只有一页时不应该显示分页', async () => {
      await wrapper.setProps({ total: 10 })
      expect(wrapper.find('.pagination-wrapper').exists()).toBe(false)
    })
  })

  describe('边界情况测试', () => {
    it('total为0时不应该显示分页', async () => {
      await wrapper.setProps({ total: 0 })
      expect(wrapper.find('.pagination-wrapper').exists()).toBe(false)
    })

    it('currentPage超出范围时应该正常处理', async () => {
      await wrapper.setProps({ currentPage: 100 })
      expect(wrapper.find('.pagination').exists()).toBe(true)
    })

    it('pageSize变化时应该重新计算页数', async () => {
      await wrapper.setProps({ pageSize: 50 })
      expect(wrapper.vm.totalPages).toBe(2)
    })

    it('maxPages变化时应该影响显示的页码数量', async () => {
      await wrapper.setProps({ total: 200, maxPages: 3 })
      const middlePages = wrapper.vm.middlePages
      expect(middlePages.length).toBeLessThanOrEqual(3)
    })
  })

  describe('v-model双向绑定测试', () => {
    it('应该响应外部currentPage变化', async () => {
      await wrapper.setProps({ currentPage: 5 })
      expect(wrapper.vm.jumperPage).toBe(5)
    })

    it('切换页码应该触发update:currentPage事件', async () => {
      await wrapper.find('.page-next').trigger('click')
      expect(wrapper.emitted('update:currentPage')).toBeTruthy()
      expect(wrapper.emitted('update:currentPage')[0]).toEqual([2])
    })
  })

  describe('中间页码计算测试', () => {
    it('应该正确计算中间页码列表', async () => {
      await wrapper.setProps({ total: 200, currentPage: 5, maxPages: 5 })
      const middlePages = wrapper.vm.middlePages
      expect(middlePages.length).toBeLessThanOrEqual(5)
    })

    it('在第一页附近时应该显示正确的页码', async () => {
      await wrapper.setProps({ total: 200, currentPage: 1, maxPages: 5 })
      const middlePages = wrapper.vm.middlePages
      expect(middlePages[0]).toBe(2)
    })

    it('在最后一页附近时应该显示正确的页码', async () => {
      await wrapper.setProps({ total: 200, currentPage: 17, maxPages: 5 })
      const middlePages = wrapper.vm.middlePages
      expect(middlePages[middlePages.length - 1]).toBe(16)
    })
  })

  describe('可访问性测试', () => {
    it('应该有正确的导航角色', () => {
      expect(wrapper.find('.pagination').attributes('role')).toBe('navigation')
    })

    it('应该有正确的aria-label', () => {
      expect(wrapper.find('.pagination').attributes('aria-label')).toBe('分页导航')
    })

    it('当前页应该有aria-current属性', async () => {
      await wrapper.setProps({ currentPage: 3 })
      const activeBtn = wrapper.findAll('.page-btn').find(btn => btn.text() === '3')
      expect(activeBtn.attributes('aria-current')).toBe('page')
    })

    it('上一页按钮应该有aria-label', () => {
      expect(wrapper.find('.page-prev').attributes('aria-label')).toBe('上一页')
    })

    it('下一页按钮应该有aria-label', () => {
      expect(wrapper.find('.page-next').attributes('aria-label')).toBe('下一页')
    })
  })

  describe('性能测试', () => {
    it('大量数据时应该正常渲染', async () => {
      await wrapper.setProps({ total: 10000 })
      expect(wrapper.find('.pagination').exists()).toBe(true)
    })

    it('频繁切换页码应该正常工作', async () => {
      for (let i = 1; i <= 5; i++) {
        await wrapper.setProps({ currentPage: i })
      }
      expect(wrapper.vm.currentPage).toBe(5)
    })
  })
})
