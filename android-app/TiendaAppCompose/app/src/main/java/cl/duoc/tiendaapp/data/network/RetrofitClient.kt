package cl.duoc.tiendaapp.data.network

import cl.duoc.tiendaapp.data.api.TiendaApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // En emulador Android, 10.0.2.2 apunta al localhost del computador.
    // Si usas teléfono físico, reemplaza por la IP local del PC, por ejemplo http://192.168.1.50:8080/
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val api: TiendaApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TiendaApi::class.java)
    }
}
