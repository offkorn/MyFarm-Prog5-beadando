<template>
  <div class="backdrop" @click.self="close">

    <div class="popup">

      <h2 class="title">Add New Parcel</h2>

      <div class="form-grid">

        <!-- NAME -->
        <label>Name</label>
        <input type="text" v-model="form.name" placeholder="e.g. 12 A"/>

        <!-- TYPE -->
        <label>Crop Type</label>
        <select v-model="form.cropType">
          <option disabled value="">Select type</option>
          <option v-for="t in CROP_TYPES" :key="t">{{ t }}</option>
        </select>

        <!-- AREA -->
        <label>Area (Ha)</label>
        <input type="number" v-model.number="form.areaHa" min="0" step="0.1"/>

      </div>

      <button class="save-btn" @click="save">Save</button>

    </div>

  </div>
</template>


<script setup>
import { ref } from "vue";
import axios from "../api";
import {CROP_TYPES} from "../constants/constants.js";

const emit = defineEmits(["close", "saved"]);

const form = ref({
  name: "",
  cropType: "",
  areaHa: null
});



async function save()
{
  try
  {
    await axios.post("/parcels", form.value);
    emit("saved");
  }
  catch (e)
  {
    console.error("Save failed:", e);
  }
}

function close()
{
  emit("close");
}
</script>


<style scoped>
.backdrop
{
  position: fixed;
  inset: 0;
  backdrop-filter: blur(12px);
  background: rgba(0,0,0,0.45);
  display: flex;
  justify-content: center;
  align-items: center;
}

.popup
{
  width: 450px;
  padding: 32px;
  background: rgba(255,255,255,0.14);
  backdrop-filter: blur(20px);
  border-radius: 30px;
  box-shadow: 0 0 40px rgba(0,0,0,0.35);
  text-align: center;
}

.title
{
  color: white;
  margin-bottom: 30px;
  font-size: 28px;
}

.form-grid
{
  display: grid;
  grid-template-columns: 1fr 2fr;
  gap: 18px 24px;
  margin-bottom: 40px;
  color: white;
}

label
{
  font-size: 18px;
  opacity: 0.9;
}

input,
select
{
  width: 100%;
  padding: 10px 14px;
  border-radius: 12px;
  border: none;
  outline: none;

  background: rgba(255,255,255,0.25);
  backdrop-filter: blur(10px);
  color: white;
  font-size: 16px;
}


option
{
  color: black;
}

.save-btn
{
  width: 240px;
  padding: 14px;
  font-size: 20px;
  background: linear-gradient(90deg, #3CC651, #4FED69);
  border: none;
  border-radius: 30px;
  color: white;
  cursor: pointer;
}

.save-btn:hover
{
  transform: scale(1.05);
}

</style>
