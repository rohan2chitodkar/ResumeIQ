import api from './api'

export const analyzeResume = (file, jobDescription) => {
  const form = new FormData()
  form.append('file', file)
  form.append('jobDescription', jobDescription)
  return api.post('/resumes/analyze', form, {
    headers: { 'Content-Type': 'multipart/form-data' },
  })
}

export const getHistory  = () => api.get('/resumes/history')
export const getJobRoles = () => api.get('/job-roles')
