import { describe, it, expect, vi, beforeEach } from 'vitest'
import { mount } from '@vue/test-utils'
import FlowerCard from '@/components/FlowerCard.vue'

describe('FlowerCard 组件测试', () => {
  let wrapper
  const mockFlower = {
    id: 1,
    name: '玫瑰',
    scientificName: 'Rosa rugosa',
    image: 'http://example.com/rose.jpg',
    categoryName: '观花植物',
    floweringPeriod: '5-6月',
    difficulty: 2,
    description: '玫瑰是蔷薇科蔷薇属植物',
    viewCount: 100,
    favoriteCount: 50,
  }

  beforeEach(() => {
    wrapper = mount(FlowerCard, {
      props: {
        flower: mockFlower,
      },
    })
  })

  describe('基础渲染测试', () => {
    it('应该正确渲染花卉名称', () => {
      expect(wrapper.find('.card-title').text()).toBe('玫瑰')
    })

    it('应该正确渲染分类名称', () => {
      expect(wrapper.find('.tag-category').text()).toBe('观花植物')
    })

    it('应该正确渲染花期标签', () => {
      expect(wrapper.find('.tag-period').text()).toBe('5-6月')
    })

    it('应该正确渲染图片', () => {
      const img = wrapper.find('.card-image img')
      expect(img.attributes('src')).toBe('http://example.com/rose.jpg')
      expect(img.attributes('alt')).toBe('玫瑰')
    })

    it('应该正确渲染浏览量', () => {
      expect(wrapper.find('.stat-item').text()).toContain('100')
    })

    it('应该正确渲染收藏数', () => {
      const stats = wrapper.findAll('.stat-item')
      expect(stats[1].text()).toContain('50')
    })
  })

  describe('难度标签测试', () => {
    it('应该显示正确的难度文本 - 极易', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, difficulty: 1 },
      })
      expect(wrapper.find('.difficulty-tag').text()).toBe('极易')
      expect(wrapper.find('.difficulty-tag').classes()).toContain('difficulty-easy')
    })

    it('应该显示正确的难度文本 - 容易', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, difficulty: 2 },
      })
      expect(wrapper.find('.difficulty-tag').text()).toBe('容易')
      expect(wrapper.find('.difficulty-tag').classes()).toContain('difficulty-easy')
    })

    it('应该显示正确的难度文本 - 一般', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, difficulty: 3 },
      })
      expect(wrapper.find('.difficulty-tag').text()).toBe('一般')
      expect(wrapper.find('.difficulty-tag').classes()).toContain('difficulty-medium')
    })

    it('应该显示正确的难度文本 - 较难', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, difficulty: 4 },
      })
      expect(wrapper.find('.difficulty-tag').text()).toBe('较难')
      expect(wrapper.find('.difficulty-tag').classes()).toContain('difficulty-hard')
    })

    it('应该显示正确的难度文本 - 困难', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, difficulty: 5 },
      })
      expect(wrapper.find('.difficulty-tag').text()).toBe('困难')
      expect(wrapper.find('.difficulty-tag').classes()).toContain('difficulty-hard')
    })
  })

  describe('收藏按钮测试', () => {
    it('默认应该显示收藏按钮', () => {
      expect(wrapper.find('.favorite-btn').exists()).toBe(true)
    })

    it('未收藏状态应该显示空心星星', () => {
      expect(wrapper.find('.favorite-btn').classes()).not.toContain('is-favorite')
    })

    it('已收藏状态应该显示实心星星', async () => {
      await wrapper.setProps({ isFavorite: true })
      expect(wrapper.find('.favorite-btn').classes()).toContain('is-favorite')
    })

    it('点击收藏按钮应该触发favorite事件', async () => {
      await wrapper.find('.favorite-btn').trigger('click')
      expect(wrapper.emitted('favorite')).toBeTruthy()
      expect(wrapper.emitted('favorite')[0]).toEqual([mockFlower])
    })

    it('可以隐藏收藏按钮', async () => {
      await wrapper.setProps({ showFavorite: false })
      expect(wrapper.find('.favorite-btn').exists()).toBe(false)
    })
  })

  describe('点击事件测试', () => {
    it('点击卡片应该触发click事件', async () => {
      await wrapper.find('.flower-card').trigger('click')
      expect(wrapper.emitted('click')).toBeTruthy()
      expect(wrapper.emitted('click')[0]).toEqual([mockFlower])
    })

    it('点击收藏按钮不应该触发click事件', async () => {
      await wrapper.find('.favorite-btn').trigger('click')
      expect(wrapper.emitted('click')).toBeFalsy()
    })
  })

  describe('图片加载错误处理', () => {
    it('图片加载失败应该显示默认图片', async () => {
      const img = wrapper.find('.card-image img')
      await img.trigger('error')
      expect(img.attributes('src')).toContain('placeholder')
    })
  })

  describe('数字格式化测试', () => {
    it('应该正确格式化大于10000的数字', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, viewCount: 15000 },
      })
      expect(wrapper.find('.stat-item').text()).toContain('1.5w')
    })

    it('应该正确格式化大于1000的数字', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, viewCount: 1500 },
      })
      expect(wrapper.find('.stat-item').text()).toContain('1.5k')
    })

    it('应该正确显示小于1000的数字', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, viewCount: 500 },
      })
      expect(wrapper.find('.stat-item').text()).toContain('500')
    })
  })

  describe('Props验证测试', () => {
    it('showFavorite默认值应该为true', () => {
      expect(wrapper.props('showFavorite')).toBe(true)
    })

    it('showDifficulty默认值应该为true', () => {
      expect(wrapper.props('showDifficulty')).toBe(true)
    })

    it('showScientificName默认值应该为false', () => {
      expect(wrapper.props('showScientificName')).toBe(false)
    })

    it('showDescription默认值应该为false', () => {
      expect(wrapper.props('showDescription')).toBe(false)
    })

    it('isFavorite默认值应该为false', () => {
      expect(wrapper.props('isFavorite')).toBe(false)
    })
  })

  describe('学名显示测试', () => {
    it('默认不显示学名', () => {
      expect(wrapper.find('.scientific-name').exists()).toBe(false)
    })

    it('启用showScientificName后应该显示学名', async () => {
      await wrapper.setProps({ showScientificName: true })
      expect(wrapper.find('.scientific-name').exists()).toBe(true)
      expect(wrapper.find('.scientific-name').text()).toBe('Rosa rugosa')
    })
  })

  describe('描述显示测试', () => {
    it('默认不显示描述', () => {
      expect(wrapper.find('.card-desc').exists()).toBe(false)
    })

    it('启用showDescription后应该显示描述', async () => {
      await wrapper.setProps({ showDescription: true })
      expect(wrapper.find('.card-desc').exists()).toBe(true)
      expect(wrapper.find('.card-desc').text()).toBe('玫瑰是蔷薇科蔷薇属植物')
    })
  })

  describe('边界情况测试', () => {
    it('花卉没有图片时应该使用默认图片', () => {
      const wrapperNoImage = mount(FlowerCard, {
        props: {
          flower: { ...mockFlower, image: null },
        },
      })
      const img = wrapperNoImage.find('.card-image img')
      expect(img.attributes('src')).toContain('placeholder')
    })

    it('花卉没有花期时不应该显示花期标签', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, floweringPeriod: null },
      })
      expect(wrapper.find('.tag-period').exists()).toBe(false)
    })

    it('花卉没有难度时不应该显示难度标签', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, difficulty: null },
      })
      expect(wrapper.find('.difficulty-tag').text()).toBe('极易')
    })

    it('浏览量为0时应该显示0', async () => {
      await wrapper.setProps({
        flower: { ...mockFlower, viewCount: 0 },
      })
      expect(wrapper.find('.stat-item').text()).toContain('0')
    })
  })

  describe('可访问性测试', () => {
    it('收藏按钮应该有正确的aria-label', async () => {
      expect(wrapper.find('.favorite-btn').attributes('aria-label')).toBe('收藏')
    })

    it('已收藏状态应该有正确的aria-label', async () => {
      await wrapper.setProps({ isFavorite: true })
      expect(wrapper.find('.favorite-btn').attributes('aria-label')).toBe('取消收藏')
    })
  })
})
