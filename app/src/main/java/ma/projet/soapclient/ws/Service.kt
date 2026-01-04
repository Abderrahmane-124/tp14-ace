package ma.projet.soapclient.ws

import ma.projet.soapclient.beans.Compte
import ma.projet.soapclient.beans.TypeCompte
import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE
import java.text.SimpleDateFormat
import java.util.*

/**
 * Service SOAP pour la gestion des comptes bancaires.
 * 
 * Cette classe encapsule toute la communication avec le service web SOAP
 * en utilisant la bibliothèque ksoap2.
 */
class Service {
    companion object {
        private const val NAMESPACE = "http://ws.soapAcount/"
        // 10.0.2.2 est l'adresse IP spéciale pour accéder au localhost 
        // depuis l'émulateur Android
        private const val URL = "http://10.0.2.2:8082/services/ws"
        private const val METHOD_GET_COMPTES = "getComptes"
        private const val METHOD_CREATE_COMPTE = "createCompte"
        private const val METHOD_DELETE_COMPTE = "deleteCompte"
    }

    /**
     * Récupère la liste des comptes via le service SOAP.
     * 
     * @return Liste des comptes bancaires
     */
    fun getComptes(): List<Compte> {
        val request = SoapObject(NAMESPACE, METHOD_GET_COMPTES)
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)
        val comptes = mutableListOf<Compte>()

        try {
            transport.call("", envelope)
            val response = envelope.bodyIn as SoapObject
            for (i in 0 until response.propertyCount) {
                val soapCompte = response.getProperty(i) as SoapObject
                val compte = Compte(
                    id = soapCompte.getPropertySafelyAsString("id")?.toLongOrNull(),
                    solde = soapCompte.getPropertySafelyAsString("solde")?.toDoubleOrNull() ?: 0.0,
                    dateCreation = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(
                        soapCompte.getPropertySafelyAsString("dateCreation") ?: ""
                    ) ?: Date(),
                    type = TypeCompte.valueOf(
                        soapCompte.getPropertySafelyAsString("type") ?: "COURANT"
                    )
                )
                comptes.add(compte)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return comptes
    }

    /**
     * Crée un nouveau compte via le service SOAP.
     * 
     * @param solde Solde initial du compte
     * @param type Type du compte (COURANT ou EPARGNE)
     * @return true si la création a réussi, false sinon
     */
    fun createCompte(solde: Double, type: TypeCompte): Boolean {
        val request = SoapObject(NAMESPACE, METHOD_CREATE_COMPTE).apply {
            addProperty("solde", solde)
            addProperty("type", type.name)
        }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)

        return try {
            transport.call("", envelope)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Supprime un compte en fonction de son ID via le service SOAP.
     * 
     * @param id Identifiant du compte à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    fun deleteCompte(id: Long): Boolean {
        val request = SoapObject(NAMESPACE, METHOD_DELETE_COMPTE).apply {
            addProperty("id", id)
        }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)

        return try {
            transport.call("", envelope)
            envelope.response as? Boolean ?: true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
