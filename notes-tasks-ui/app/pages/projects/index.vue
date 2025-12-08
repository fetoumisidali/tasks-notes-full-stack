<template>
    <div class="p-2">
        <div class="grid lg:grid-cols-4 sm:grid-cols-2 gap-2">
            <ProjectsStatCard :stat="{title:'All Projects',value:10}" />
            <ProjectsStatCard :stat="{title:'Total Tasks',value:120}" />
        </div>

    </div>
</template>

<script setup lang="ts">
useHead({
    title: 'All Projects'
})
</script>