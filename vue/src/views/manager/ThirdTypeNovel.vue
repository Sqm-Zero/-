<template>
    <CommonPage fetchUrl="/novels/first" type="都市小说" />
</template>

<script>
import CommonPage from '@/components/CommonPage.vue';

export default {
    name: 'ThirdTypeNovel',
    components: {
        CommonPage
    }
}
</script>