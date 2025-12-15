<template>

  <div class="backdrop" @click.self="close">

    <div class="popup">

      <h2 class="title">Edit vehicle</h2>

      <div class="form-grid">

        <!-- Brand -->
        <label>Brand</label>
        <select v-model="form.brand">
          <option disabled value="">Select brand</option>
          <option v-for="b in VEHICLE_BRANDS" :key="b" :value="b">{{ b }}</option>
        </select>

        <!-- Model -->
        <label>Model</label>
        <select v-model="form.model">
          <option v-for="m in VEHICLE_MODELS[form.brand] || []" :key="m" :value="m">{{ m }}</option>
        </select>

        <!-- Type -->
        <label>Type</label>
        <select v-model="form.vehicleType">
          <option v-for="t in VEHICLE_TYPES" :key="t" :value="t">{{ t }}</option>
        </select>

        <!-- Year -->
        <label>Built Year</label>
        <select v-model="form.year">
          <option v-for="y in years" :key="y">{{ y }}</option>
        </select>

        <!-- Purchase -->
        <label>Purchase Date</label>
        <input type="date" v-model="form.purchaseDate"/>

        <!-- Last Maintenance -->
        <label>Last Maintenance</label>
        <input type="date" v-model="form.lastMaintenance"/>

        <!-- Need repair -->
        <label>Needs Repair</label>
        <div class="toggle">
          <input type="checkbox" id="rep" v-model="form.needRepair">
          <label for="rep">{{ form.needRepair ? "Yes" : "No" }}</label>
        </div>

      </div>


      <div class="btn-row">
        <button class="delete-btn" @click="deleteItem">Delete</button>
        <button class="save-btn" @click="save">Save</button>
      </div>



    </div>

  </div>

</template>


<script setup>
import { ref, watch } from "vue"
import axios from "../api"

const props = defineProps({
  vehicle: Object
})
const form = ref({
  id: props.vehicle.id,
  brand: props.vehicle.brand,
  model: props.vehicle.model,
  vehicleType: props.vehicle.vehicleType,
  year: props.vehicle.year,
  purchaseDate: props.vehicle.purchaseDate,
  lastMaintenance: props.vehicle.lastMaintenance,
  needRepair: props.vehicle.needRepair
})


const emit = defineEmits(["close", "saved", "deleted"])

/* Dropdown data */
import { VEHICLE_BRANDS } from "../constants/constants.js";
import { VEHICLE_MODELS } from "../constants/constants.js";
import { VEHICLE_TYPES } from "../constants/constants.js";

const years = Array.from({length: 2025 - 1980 + 1}, (_, i) => 1980 + i)



/* When opening modal, fill data */
watch(
    () => props.vehicle,
    (v) => {
      if (!v) return;
      form.value = { ...v };
    },
    { immediate: true }
)

async function save()
{
  try
  {

    if (form.value.purchaseDate === "") form.value.purchaseDate = null;
    if (form.value.lastMaintenance === "") form.value.lastMaintenance = null;

    if (form.value.year != null)
    {
      form.value.year = Number(form.value.year);
    }

    await axios.put(`/vehicles/${form.value.id}/update`, form.value);

    emit("saved");

  }
  catch (e)
  {
    console.error("Update failed:", e);
  }
}



async function deleteItem()
{
  try {
    await axios.delete(`/vehicles/${form.value.id}`);
    emit("deleted");
  } catch (e) {
    console.error("Delete failed:", e);
  }
}


function close()
{
  emit("close")
}

</script>


<style scoped>
/* BACKDROP */
.backdrop {
  position: fixed;
  inset: 0;
  backdrop-filter: blur(12px);
  background: rgba(0,0,0,0.4);
  display: flex;
  justify-content: center;
  align-items: center;
}

/* POPUP */
.popup {
  width: 620px;
  padding: 32px;
  background: rgba(255,255,255,0.12);
  backdrop-filter: blur(20px);
  border-radius: 28px;
  box-shadow: 0 0 40px rgba(0,0,0,0.35);
  text-align: center;
}

.title {
  color: white;
  font-size: 26px;
  margin-bottom: 25px;
}

/* GRID */
.form-grid {
  display: grid;
  grid-template-columns: 1fr 2fr;
  row-gap: 18px;
  column-gap: 24px;
  margin-bottom: 30px;
  color: white;
  align-items: center;
}

label {
  font-size: 18px;
  opacity: 0.9;
}


/* INPUTS */
select,
input[type="date"] {
  width: 100%;
  padding: 10px 14px;
  border-radius: 12px;
  border: none;
  background: rgba(255,255,255,0.25);
  color: white;
  backdrop-filter: blur(10px);
}

option { color: black; }

/* TOGGLE */
.toggle {
  display: flex;
  gap: 12px;
  align-items: center;
}

/* SAVE BUTTON */
.btn-row
{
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

/* DELETE TEXT */
.delete-text {
  margin-top: 20px;
  color: #ff6b6b;
  cursor: pointer;
}

/* CONFIRM DELETE */
.confirm-box {
  position: fixed;
  inset: 0;
  display: flex;
  justify-content: center;
  align-items: center;
}

.confirm-content {
  background: rgba(0,0,0,0.75);
  padding: 20px 30px;
  border-radius: 12px;
  color: white;
}

.confirm-buttons {
  display: flex;
  justify-content: space-between;
  margin-top: 15px;
}

.cancel-btn, .delete-btn {
  padding: 8px 18px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
}

.cancel-btn {
  background: gray;
}


</style>
