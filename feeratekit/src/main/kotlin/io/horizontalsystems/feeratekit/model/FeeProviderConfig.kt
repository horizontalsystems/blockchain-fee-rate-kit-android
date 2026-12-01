package io.horizontalsystems.feeratekit.model

data class FeeProviderConfig(
    val ethEvmUrl: String,
    val ethEvmAuth: String? = null,
    val ethEvmHeaders: Map<String, String> = emptyMap(),
    val bscEvmUrl: String,
    val mempoolSpaceUrl: String,
    val blockCypherUrl: String,
    val torEnabled: Boolean,
){

    companion object{
        fun defaultBscEvmUrl(): String = "https://bsc-dataseed.binance.org"

        fun infuraUrl(projectId: String): String {
            return "https://mainnet.infura.io/v3/$projectId"
        }
    }
}
