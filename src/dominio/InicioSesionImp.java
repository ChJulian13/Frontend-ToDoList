/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import com.google.gson.Gson;
import conexion.ConexionAPI;
import dto.RSAutenticacionUsuario;
import java.net.HttpURLConnection;
import pojo.RespuestaHTTP;
import utilidad.Constantes;

/**
 *
 * @author julia
 */
public class InicioSesionImp {
    public static RSAutenticacionUsuario verificarCredenciales(String rfc, String password) {
        RSAutenticacionUsuario respuesta = new RSAutenticacionUsuario();
        String parametros = "rfc=" + rfc + "&password=" + password;
        String URL = Constantes.URL_WS + "autenticacion/usuario";
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, "POST", parametros, "application/x-www-form-urlencoded");
        
        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            try {
                Gson gson = new Gson();
                respuesta = gson.fromJson(respuestaAPI.getContenido(), RSAutenticacionUsuario.class);
            } catch (Exception e) {
                respuesta.setError(true);
                respuesta.setMensaje("Los sentimos, hubo un error al obtener la información");
            }
        } else {
            respuesta.setError(true);
            switch (respuestaAPI.getCodigo()) {
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.setMensaje(String.valueOf(Constantes.ERROR_MALFORMED_URL));
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                case HttpURLConnection.HTTP_BAD_REQUEST:
                    respuesta.setMensaje("Datos requeridos para poder realizar la operación solicitada");
                    break;
                default:
                    respuesta.setMensaje("Lo sentimos, hay problemas para verificar sus credenciales en este momento, por favor inténtelo más tarde");
            }
        }
        
        return respuesta;
    }
}
