<template>
  <div class="backdrop" @click.self="close">

    <div class="popup">

      <h2 class="title">Edit Work</h2>

      <div class="form-grid">

        <!-- WORK TYPE -->
        <label>Work Type</label>
        <select v-model="form.workType">
          <option v-for="t in WORK_TYPES" :key="t">{{ t }}</option>
        </select>

        <!-- PARCEL -->
        <label>Parcel</label>
        <select v-model="form.parcelId">
          <option v-for="p in parcels" :key="p.id" :value="p.id">
            {{ p.name }}
          </option>
        </select>

        <!-- VEHICLE -->
        <label>Vehicle</label>
        <select v-model="form.vehicleId">
          <option v-for="v in vehicles" :key="v.id" :value="v.id">
            {{ v.brand }} {{ v.model }}
          </option>
        </select>

        <!-- CREATED BY -->
        <label>Created By</label>
        <input type="text" v-model="form.createdBy" placeholder="Admin or username" />

        <!-- DONE BY -->
        <label>Done By</label>
        <input type="text" v-model="form.doneBy" placeholder="Username or empty" />

        <!-- START TIME -->
        <label>Start Time</label>
        <input type="text" v-model="form.startTime" placeholder="YYYY-MM-DD HH:mm:ss" />

        <!-- END TIME -->
        <label>End Time</label>
        <input type="text" v-model="form.endTime" placeholder="null or date" />

        <!-- STATUS -->
        <label>Status</label>
        <select v-model="form.done">
          <option :value="true">Done</option>
          <option :value="false">Active</option>
        </select>

      </div>

      <div class="btn-row">
        <button class="delete-btn" @click="deleteItem">Delete</button>
        <button class="save-btn" @click="save">Save</button>
      </div>

    </div>

  </div>
</template>



<script setup>
import { ref, watch, onMounted } from "vue";
import axios from "../api";
import {WORK_TYPES} from "../constants/constants.js";

const props = defineProps({
  work: Object
});

const emit = defineEmits(["close", "saved", "deleted"]);

const form = ref({});

// lists
const parcels = ref([]);
const vehicles = ref([]);

// dropdown items - constants.js



// load parcel and vehicle lists
async function loadLists() {
  parcels.value = (await axios.get("/parcels")).data;
  vehicles.value = (await axios.get("/vehicles")).data;
}

onMounted(() => loadLists());

/* Load selected work into form */
watch(
    () => props.work,
    (w) => {
      form.value = {
        ...w,
        doneBy: w.doneBy || "",
        createdBy: w.createdBy || "",
        endTime: w.endTime || "",
      };
    },
    { immediate: true }
);

async function save() {
  try {
    await axios.put(`/works/${form.value.id}`, form.value);
    emit("saved");
  } catch (e) {
    console.error("Update failed:", e);
  }
}

async function deleteItem() {
  try {
    await axios.delete(`/works/${form.value.id}`);
    emit("deleted");
  } catch (e) {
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
  width: 500px;
  padding: 32px;
  background: rgba(255,255,255,0.14);
  backdrop-filter: blur(20px);
  border-radius: 30px;
  text-align: center;
  box-shadow: 0 0 40px rgba(0,0,0,0.35);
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

.btn-row {
  display: flex;
  justify-content: space-between;
}

.save-btn {
  width: 160px;
  padding: 14px;
  font-size: 18px;
  background: linear-gradient(90deg, #3CC651, #4FED69);
  border: none;
  border-radius: 30px;
  color: white;
  cursor: pointer;
}

.delete-btn {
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
.delete-btn:hover {
  transform: scale(1.05);
}
</style>
