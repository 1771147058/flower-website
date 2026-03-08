<template>
  <div class="flower-form-page">
    <el-card shadow="never">
      <template #header>
        <div class="card-header">
          <span>{{ isEdit ? '编辑花卉' : '新增花卉' }}</span>
          <el-button @click="$router.back()">返回</el-button>
        </div>
      </template>

      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="120px"
        style="max-width: 800px"
      >
        <el-form-item label="花卉名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入花卉名称" />
        </el-form-item>

        <el-form-item label="学名" prop="scientificName">
          <el-input v-model="form.scientificName" placeholder="请输入学名" />
        </el-form-item>

        <el-form-item label="别名" prop="alias">
          <el-input v-model="form.alias" placeholder="多个别名用逗号分隔" />
        </el-form-item>

        <el-form-item label="分类" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择分类">
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="花卉图片" prop="images">
          <el-upload
            v-model:file-list="fileList"
            action="/api/upload/image"
            list-type="picture-card"
            :on-success="handleUploadSuccess"
            :on-remove="handleUploadRemove"
            :before-upload="beforeUpload"
            multiple
          >
            <el-icon><Plus /></el-icon>
          </el-upload>
        </el-form-item>

        <el-form-item label="形态特征" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="4"
            placeholder="请输入形态特征描述"
          />
        </el-form-item>

        <el-form-item label="生长习性" prop="habit">
          <el-input
            v-model="form.habit"
            type="textarea"
            :rows="3"
            placeholder="请输入生长习性"
          />
        </el-form-item>

        <el-form-item label="分布区域" prop="distribution">
          <el-input v-model="form.distribution" placeholder="请输入分布区域" />
        </el-form-item>

        <el-form-item label="花期" prop="floweringPeriod">
          <el-input v-model="form.floweringPeriod" placeholder="如：3-5月" />
        </el-form-item>

        <el-form-item label="花语" prop="flowerLanguage">
          <el-input v-model="form.flowerLanguage" placeholder="请输入花语" />
        </el-form-item>

        <el-divider content-position="left">养护要点</el-divider>

        <el-form-item label="光照需求" prop="lightRequirement">
          <el-input v-model="form.lightRequirement" placeholder="如：喜光/耐阴" />
        </el-form-item>

        <el-form-item label="水分需求" prop="waterRequirement">
          <el-input v-model="form.waterRequirement" placeholder="如：喜湿润/耐旱" />
        </el-form-item>

        <el-form-item label="土壤要求" prop="soilRequirement">
          <el-input v-model="form.soilRequirement" placeholder="如：疏松肥沃的土壤" />
        </el-form-item>

        <el-form-item label="适宜温度" prop="temperature">
          <el-input v-model="form.temperature" placeholder="如：15-25℃" />
        </el-form-item>

        <el-form-item label="施肥建议" prop="fertilizer">
          <el-input
            v-model="form.fertilizer"
            type="textarea"
            :rows="2"
            placeholder="请输入施肥建议"
          />
        </el-form-item>

        <el-form-item label="繁殖方式" prop="propagation">
          <el-input v-model="form.propagation" placeholder="如：播种/扦插/分株" />
        </el-form-item>

        <el-form-item label="养护难度" prop="difficulty">
          <el-rate v-model="form.difficulty" :max="5" show-text />
        </el-form-item>

        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :value="1">上架</el-radio>
            <el-radio :value="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" :loading="saving" @click="handleSubmit">
            {{ isEdit ? '保存修改' : '立即创建' }}
          </el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { getFlowerDetail, createFlower, updateFlower } from '@/api/flower'
import { getCategoryList } from '@/api/category'

const route = useRoute()
const router = useRouter()

// 状态
const saving = ref(false)
const categories = ref([])
const fileList = ref([])
const formRef = ref(null)

// 是否编辑模式
const isEdit = computed(() => !!route.params.id)

// 表单数据
const form = reactive({
  name: '',
  scientificName: '',
  alias: '',
  categoryId: '',
  images: [],
  description: '',
  habit: '',
  distribution: '',
  floweringPeriod: '',
  flowerLanguage: '',
  lightRequirement: '',
  waterRequirement: '',
  soilRequirement: '',
  temperature: '',
  fertilizer: '',
  propagation: '',
  difficulty: 3,
  status: 1,
})

// 验证规则
const rules = {
  name: [
    { required: true, message: '请输入花卉名称', trigger: 'blur' },
  ],
  categoryId: [
    { required: true, message: '请选择分类', trigger: 'change' },
  ],
  difficulty: [
    { required: true, message: '请选择养护难度', trigger: 'change' },
  ],
}

// 获取分类列表
const fetchCategories = async () => {
  try {
    const result = await getCategoryList()
    categories.value = result || []
  } catch (error) {
    console.error('Fetch categories error:', error)
  }
}

// 获取花卉详情
const fetchFlowerDetail = async () => {
  try {
    const id = route.params.id
    const result = await getFlowerDetail(id)
    
    // 填充表单
    Object.keys(form).forEach(key => {
      if (result[key] !== undefined) {
        form[key] = result[key]
      }
    })
    
    // 处理图片列表
    if (result.images && result.images.length > 0) {
      fileList.value = result.images.map((url, index) => ({
        name: `image-${index}`,
        url,
      }))
    }
  } catch (error) {
    console.error('Fetch flower detail error:', error)
    ElMessage.error('获取花卉详情失败')
    router.back()
  }
}

// 上传前验证
const beforeUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt5M = file.size / 1024 / 1024 < 5

  if (!isImage) {
    ElMessage.error('只能上传图片文件')
    return false
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过 5MB')
    return false
  }
  return true
}

// 上传成功
const handleUploadSuccess = (response, file) => {
  form.images.push(response.data.url)
}

// 移除图片
const handleUploadRemove = (file) => {
  const url = file.response?.data?.url || file.url
  const index = form.images.indexOf(url)
  if (index > -1) {
    form.images.splice(index, 1)
  }
}

// 提交表单
const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  
  saving.value = true
  try {
    if (isEdit.value) {
      await updateFlower(route.params.id, form)
      ElMessage.success('修改成功')
    } else {
      await createFlower(form)
      ElMessage.success('创建成功')
    }
    router.push('/admin/flowers')
  } catch (error) {
    console.error('Submit error:', error)
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  fetchCategories()
  if (isEdit.value) {
    fetchFlowerDetail()
  }
})
</script>

<style lang="scss" scoped>
.flower-form-page {
  .card-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
  
  :deep(.el-upload--picture-card) {
    width: 100px;
    height: 100px;
  }
  
  :deep(.el-upload-list--picture-card .el-upload-list__item) {
    width: 100px;
    height: 100px;
  }
}
</style>
