<template>
  <div class="backdrop" @click.self="close">

    <div class="popup">

      <h2 class="title">Edit Parcel</h2>

      <div class="form-grid">

        <!-- NAME -->
        <label>Name</label>
        <input type="text" v-model="form.name"/>

        <!-- TYPE -->
        <label>Crop Type</label>
        <select v-model="form.cropType">
          <option v-for="t in CROP_TYPES" :key="t">{{ t }}</option>
        </select>

        <!-- AREA -->
        <label>Area (Ha)</label>
        <input type="number" min="0" v-model.number="form.areaHa"/>

      </div>

      <div class="btn-row">
        <button class="delete-btn" @click="deleteItem">Delete</button>
        <button class="save-btn" @click="save">Save</button>
      </div>

    </div>

  </div>
</template>


<script setup>
import { ref, watch } from "vue";
import axios from "../api";
import { CROP_TYPES } from "../constants/constants.js";

const props = defineProps({
  parcel: Object
});

const emit = defineEmits(["close", "saved", "deleted"]);

const form = ref({});


/* Load selected parcel into form */
watch(
    () => props.parcel,
    (p) => {
      form.value = { ...p };
    },
    { immediate: true }
);

async function save()
{
  try
  {
    await axios.put(`/parcels/${form.value.id}`, form.value);
    emit("saved");
  } catch (e) {
    console.error("Update failed:", e);
  }
}

async function deleteItem()
{
  try
  {
    await axios.delete(`/parcels/${form.value.id}`);
    emit("deleted");
  }
  catch (e)
  {
    console.error("Delete failed:", e);
  }
}

function close() {
  emit("close");
}
</script>


<style scoped>
.backdrop {
  position: fixed;
  inset: 0;
  backdrop-filter: blur(12px);
  background: rgba(0,0,0,0.45);
  display: flex;
  justify-content: center;
  align-items: center;
}

.popup {
  width: 450px;
  padding: 32px;
  background: rgba(255,255,255,0.14);
  backdrop-filter: blur(20px);
  border-radius: 30px;
  text-align: center;
}

.title {
  color: white;
  margin-bottom: 30px;
  font-size: 28px;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 2fr;
  gap: 18px 24px;
  margin-bottom: 40px;
  color: white;

}

label {
  font-size: 18px;
  opacity: 0.9;
}

input
 {
  width: 90%;
  padding: 14px 18px; /* nagyobb, egységes belső tér */
  border-radius: 14px;
  border: none;
  outline: none;
  background: rgba(255,255,255,0.28);
  backdrop-filter: blur(10px);
  color: white;
  font-size: 16px;
}


select
{
  width: 100%;
  padding: 14px 18px; /* nagyobb, egységes belső tér */
  border-radius: 14px;
  border: none;
  outline: none;
  background: rgba(255,255,255,0.28);
  backdrop-filter: blur(10px);
  color: white;
  font-size: 16px;
}




.btn-row {
  display: flex;
  justify-content: space-between;
}

.save-btn
{
  width: 160px;
  padding: 14px;
  font-size: 18px;
  background: linear-gradient(90deg, #3CC651, #4FED69);
  border: none;
  border-radius: 30px;
  color: white;
  cursor: pointer;
}

.delete-btn
{
  width: 160px;
  padding: 14px;
  font-size: 18px;
  background: #ff4d4d;
  border: none;
  border-radius: 30px;
  color: white;
  cursor: pointer;
}


.save-btn:hover,
.delete-btn:hover
{
  transform: scale(1.05);
}


</style>
