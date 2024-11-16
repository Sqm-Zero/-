<template>
    <CommonPage fetchUrl="/novels/first" type="玄幻小说" />
</template>

<script>
import CommonPage from '@/components/CommonPage.vue';

export default {
    name: 'FirstTypeNovel',
    components: {
        CommonPage
    }
}
</script>