import java.io.File

class Warehouse {


    private var products: MutableList<Product> = mutableListOf() //encapsulation

    // 1. Add product
    fun addProduct(product: Product) {
        products.add(product)
    }

    //2.Search by name
    fun searchByName(name: String): List<Product> {
        return products.filter { it.name.lowercase() == name.lowercase() }.sortedBy { it.name }
    }

    //3.Search by date
    fun searchByDate(date: String): List<Product> {
        return products.filter { it.date == date }.sortedBy { it.name }
    }

    //4.Winter products
    fun searchBySeason(season: String): List<Product> {
        return products.filter { it.season.lowercase() == season.lowercase() }.sortedBy { it.name }
    }

    //5.removeseroquantity
    fun removeZeroQuantity() {
        products.removeIf { it.quantity == 0 }
    }

    //6.savetofile
    fun saveToFile(filename: String) {
        val file = File(filename)
        file.printWriter().use { out ->
            for (p in products) {
                out.println("${p.name},${p.season},${p.quantity}, ${p.price}, ${p.date}, ${p.type}")
            }
        }
    }

    //7.Show all
    fun showAll() {
        for (p in products.sortedBy { it.name }) {
            println(p)
        }
    }
}

