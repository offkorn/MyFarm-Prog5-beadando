<template>
  <div class="backdrop" @click.self="close">

    <div class="popup">

      <h2 class="title">Add New Work</h2>

      <div class="form-grid">

        <!-- WORK TYPE -->
        <label>Work Type</label>
        <select v-model="form.workType">
          <option disabled value="">Select work</option>
          <option v-for="t in WORK_TYPES" :key="t">{{ t }}</option>
        </select>

        <!-- VEHICLE -->
        <label>Vehicle</label>
        <select v-model="form.vehicleId">
          <option disabled value="">Select vehicle</option>
          <option v-for="v in vehicles" :key="v.id" :value="v.id">
            {{ v.brand }} - {{ v.model }}
          </option>
        </select>

        <!-- PARCEL -->
        <label>Parcel</label>
        <select v-model="form.parcelId">
          <option disabled value="">Select parcel</option>
          <option v-for="p in parcels" :key="p.id" :value="p.id">
            {{ p.name }} ({{ p.cropType }})
          </option>
        </select>

      </div>

      <button class="save-btn" @click="save">Save</button>

    </div>

  </div>
</template>


<script setup>
import { ref, onMounted } from "vue";
import axios from "../api";
import { WORK_TYPES } from "../constants/constants.js"; /* dropdown lists */

const emit = defineEmits(["close", "saved"]);



const vehicles = ref([]);
const parcels = ref([]);

const form = ref({
  workType: "",
  vehicleId: "",
  parcelId: "",
  createdBy: "",
  doneBy: "",
  startTime: "",
  endTime: "",
  done: false
});

/* load dropdowns */
onMounted(async () => {
  const vRes = await axios.get("/vehicles");
  vehicles.value = vRes.data;

  const pRes = await axios.get("/parcels");
  parcels.value = pRes.data;
});

/* save */
async function save()
{
  try {

    await axios.post("/works", form.value);
    emit("saved");
  }
  catch (err)
  {
    console.error("Failed to save work:", err);
  }
}

function close()
{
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
  box-shadow: 0 0 40px rgba(0,0,0,0.35);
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

input,
select {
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

option {
  color: black;
}

.save-btn {
  width: 240px;
  padding: 14px;
  font-size: 20px;
  background: linear-gradient(90deg, #3CC651, #4FED69);
  border: none;
  border-radius: 30px;
  color: white;
  cursor: pointer;
}

.save-btn:hover {
  transform: scale(1.05);
}
</style>
