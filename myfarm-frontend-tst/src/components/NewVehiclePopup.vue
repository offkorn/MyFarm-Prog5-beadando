<template>
  <!-- BACKDROP -->
  <div class="backdrop" @click.self="close">

    <!-- POPUP -->
    <div class="popup">

      <h2 class="title">Add a new vehicle!</h2>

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
          <option disabled value="">Select model</option>
          <option v-for="m in VEHICLE_MODELS[form.brand] || []" :key="m">{{ m }}</option>
        </select>

        <!-- Type -->
        <label>Type</label>
        <select v-model="form.vehicleType">
          <option disabled value="">Select type</option>
          <option v-for="t in VEHICLE_TYPES" :key="t">{{ t }}</option>
        </select>

        <!-- Built year -->
        <label>Built Year</label>
        <select v-model="form.year">
          <option disabled value="">Select year</option>
          <option v-for="y in years" :key="y">{{ y }}</option>
        </select>

        <!-- Purchase date -->
        <label>Purchase Date</label>
        <input type="date" v-model="form.purchaseDate">

        <!-- Last maintenance -->
        <label>Last Maintenance</label>
        <input type="date" v-model="form.lastMaintenance">

      </div>

      <!-- SAVE BUTTON -->
      <button class="save-btn" @click="save">
        save
      </button>

    </div>

  </div>
</template>


<script setup>
import { ref } from "vue";
import axios from "../api";

const emit = defineEmits(["close", "saved"]);

const form = ref({
  brand: "",
  model: "",
  vehicleType: "",
  year: "",
  purchaseDate: "",
  lastMaintenance: "",
  needRepair: false
});

// Dropdown data
import { VEHICLE_BRANDS } from "../constants/constants.js";
import { VEHICLE_MODELS } from "../constants/constants.js";
import { VEHICLE_TYPES } from "../constants/constants.js";

const years = Array.from({length: 2025 - 1980 + 1}, (_, i) => 1980 + i);



// Save
async function save()
{
  try
  {
    await axios.post("/vehicles", form.value);
    emit("saved");
  }
  catch (err)
  {
    console.error("Save vehicle failed:", err);
  }
}


// Close modal
function close() {
  emit("close");
}
</script>


<style scoped>
.backdrop {
  position: fixed;
  inset: 0;
  backdrop-filter: blur(12px);
  background: rgba(0,0,0,0.4);
  display: flex;
  justify-content: center;
  align-items: center;
}

.popup {
  width: 500px;
  padding: 32px;
  background: rgba(255,255,255,0.12);
  backdrop-filter: blur(20px);
  border-radius: 30px;
  box-shadow: 0 0 40px rgba(0,0,0,0.35);
  text-align: center;
}

.title {
  color: white;
  margin-bottom: 30px;
  font-size: 28px;
}

/* Grid layout */
.form-grid {
  display: grid;
  grid-template-columns: 1fr 2fr;
  row-gap: 18px;
  column-gap: 24px;
  margin-bottom: 40px;
  color: white;
  text-align: left;

  align-items: center;
}

label {
  font-size: 20px;
  opacity: 0.9;
  display: flex;
  align-items: center;
}


select,
input[type="date"] {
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


.save-btn {
  margin-top: 20px;
  width: 240px;
  padding: 14px;
  font-size: 20px;
  font-weight: bold;

  background: linear-gradient(90deg, #3CC651, #4FED69);
  border: none;
  border-radius: 30px;
  color: #fff;
  cursor: pointer;
}

.save-btn:hover {
  transform: scale(1.05);
}
</style>
