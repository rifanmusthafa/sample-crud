new Vue({
    el: '#app',
    data: {
        products: [],
        showAddModal: false,
        isEditing: false,
        currentProduct: {
            id: null,
            name: '',
            title: '',
            price: '',
            category: '',
            image: ''
        }
    },
    methods: {
        fetchProducts() {
            fetch('/products')
                .then(res => res.json())
                .then(data => {
                    this.products = data;
                })
                .catch(err => console.error('Error fetching products:', err));
        },
        saveProduct() {
            const method = this.isEditing ? 'PUT' : 'POST';
            const url = this.isEditing ? `/products/${this.currentProduct.id}` : '/products';
            
            fetch(url, {
                method: method,
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(this.currentProduct)
            })
            .then(res => res.json())
            .then(() => {
                this.fetchProducts();
                this.closeModal();
            })
            .catch(err => console.error('Error saving product:', err));
        },
        editProduct(product) {
            this.currentProduct = { ...product };
            this.isEditing = true;
            this.showAddModal = true;
        },
        deleteProduct(id) {
            if (confirm('Are you sure you want to delete this product?')) {
                fetch(`/products/${id}`, {
                    method: 'DELETE'
                })
                .then(() => {
                    this.fetchProducts();
                })
                .catch(err => console.error('Error deleting product:', err));
            }
        },
        closeModal() {
            this.showAddModal = false;
            this.isEditing = false;
            this.currentProduct = {
                id: null,
                name: '',
                title: '',
                price: '',
                category: '',
                image: ''
            };
        }
    },
    mounted() {
        this.fetchProducts();
    }
});
