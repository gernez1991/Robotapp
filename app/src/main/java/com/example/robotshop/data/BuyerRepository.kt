
package com.example.robotshop.data

class BuyerRepository(private val dao: BuyerDao) {
    fun getAll() = dao.getAll()
    suspend fun addBuyer(buyer: Buyer) = dao.insert(buyer)
}
