<template>
  <div class="backdrop" @click.self="emit('close')">
    <div class="popup">

      <h2 class="title">{{ title }}</h2>
      <p class="msg">{{ message }}</p>

      <div class="btn-row">
        <button class="cancel" @click="emit('close')">Cancel</button>
        <button class="action" @click="confirmAction">{{ buttonText }}</button>
      </div>

    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  title: String,
  message: String,
  buttonText: String,
  onConfirm: Function
})

const emit = defineEmits(["close", "confirmed"])

function confirmAction()
{
  props.onConfirm()
  emit("confirmed")
}
</script>

<style scoped>
.backdrop
{
  position: fixed;
  inset: 0;
  background: rgba(0,0,0,0.55);
  display: flex;
  justify-content: center;
  align-items: center;
}

.popup
{
  width: 360px;
  background: rgba(255,255,255,0.17);
  backdrop-filter: blur(12px);
  padding: 28px;
  border-radius: 24px;
  text-align: center;
  box-shadow: 0 0 30px rgba(0,0,0,0.35);
}

.title
{
  color: white;
  font-size: 24px;
  margin-bottom: 12px;
}
.msg
{
  color: white;
  opacity: 0.85;
  margin-bottom: 22px;
}

.btn-row
{
  display: flex;
  justify-content: space-between;
}

.cancel
{
  padding: 10px 24px;
  border-radius: 20px;
  border: none;
  background: grey;
  color: white;
}
.action
{
  padding: 10px 24px;
  border-radius: 20px;
  border: none;
  background: #2ECC71;
  color: white;
}

</style>
