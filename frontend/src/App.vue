<!-- AI-assisted -->
<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const api = axios.create({ baseURL: 'http://localhost:8081/api' })
const empty = () => ({ id: null, username: '', email: '', age: null })
const users = ref([])
const form = ref(empty())
const error = ref('')

async function run(action) {
  error.value = ''
  try {
    await action()
  } catch (e) {
    error.value = e.response ? `Request failed (${e.response.status})` : 'Cannot reach the server'
  }
}
const load = () => run(async () => { users.value = (await api.get('/users')).data })
const save = () => run(async () => {
  const { id, ...body } = form.value
  if (id) await api.put(`/users/${id}`, body)
  else await api.post('/users', body)
  form.value = empty()
  await load()
})
const remove = (id) => run(async () => { await api.delete(`/users/${id}`); if (form.value.id === id) form.value = empty(); await load() })
onMounted(load)
</script>

<template>
  <main>
    <h1>User Management</h1>
    <form @submit.prevent="save">
      <input v-model="form.username" placeholder="Username" required maxlength="50">
      <input v-model="form.email" type="email" placeholder="Email" required>
      <input v-model.number="form.age" type="number" placeholder="Age" min="0" max="150">
      <button>{{ form.id ? 'Update' : 'Add' }}</button>
    </form>
    <p v-if="error" style="color: red">{{ error }}</p>
    <table border="1" cellpadding="6">
      <tr><th>ID</th><th>Username</th><th>Email</th><th>Age</th><th>Actions</th></tr>
      <tr v-for="u in users" :key="u.id">
        <td>{{ u.id }}</td><td>{{ u.username }}</td><td>{{ u.email }}</td><td>{{ u.age }}</td>
        <td><button @click="form = { ...u }">Edit</button> <button @click="remove(u.id)">Delete</button></td>
      </tr>
    </table>
  </main>
</template>
