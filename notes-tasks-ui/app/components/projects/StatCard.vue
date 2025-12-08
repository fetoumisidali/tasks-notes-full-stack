<template>
    <UCard>
        <div>
            <h2 class="font-semibold text-lg">{{ stat.title }}</h2>
            <span class="font-medium">{{ stat.value }}</span>
        </div>
    </UCard>
</template>

<script setup lang="ts">

    interface Stat{
        title:string
        value:number
    }
    defineProps<{
        stat:Stat
    }>()

</script>