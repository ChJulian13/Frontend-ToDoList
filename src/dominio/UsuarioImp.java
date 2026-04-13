/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import conexion.ConexionAPI;
import dto.Respuesta;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import pojo.RespuestaHTTP;
import pojo.Usuario;
import utilidad.Constantes;

/**
 *
 * @author julia
 */
public class UsuarioImp {

    // =========================================
    // LISTAR TODOS LOS USUARIOS
    // =========================================
    public static HashMap<String, Object> listarUsuarios() {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "usuario/listar";
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);

        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Usuario>>(){}.getType();
            List<Usuario> usuarios = gson.fromJson(respuestaAPI.getContenido(), tipoLista);
            respuesta.put(Constantes.KEY_ERROR, false);
            respuesta.put("usuarios", usuarios);
        } else {
            respuesta.put(Constantes.KEY_ERROR, true);
            switch(respuestaAPI.getCodigo()){
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.put(Constantes.KEY_MENSAJE, String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.put(Constantes.KEY_MENSAJE, String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                default:
                    respuesta.put(Constantes.KEY_MENSAJE, "Lo sentimos, hay problemas para obtener los usuarios en este momento, por favor intentelo más tarde.");
            } 
        }
        return respuesta;
    }

    // =========================================
    // OBTENER USUARIO POR ID
    // =========================================
    public static HashMap<String, Object> obtenerPorId(int id) {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "usuario/obtener/" + id;
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);
        
        if(respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK && respuestaAPI.getContenido() != null && !respuestaAPI.getContenido().trim().isEmpty()){
            Gson gson = new Gson();
            Usuario usuario = gson.fromJson(respuestaAPI.getContenido(), Usuario.class);
            respuesta.put(Constantes.KEY_ERROR, false);
            respuesta.put(Constantes.KEY_OBJETO, usuario);
        } else {
            respuesta.put(Constantes.KEY_ERROR, true);
            switch(respuestaAPI.getCodigo()) {
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.put(Constantes.KEY_MENSAJE, Constantes.MSJ_ERROR_URL);
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.put(Constantes.KEY_MENSAJE, Constantes.MSJ_ERROR_PETICION);
                    break;
                default:
                    respuesta.put(Constantes.KEY_MENSAJE, Constantes.MSJ_DEFAULT);
            }
        }
        return respuesta;
    }

    // =========================================
    // OBTENER USUARIO POR RFC
    // =========================================
    public static HashMap<String, Object> obtenerPorRfc(String rfc) {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "usuario/buscar/" + rfc;
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);
        
        if(respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK && respuestaAPI.getContenido() != null && !respuestaAPI.getContenido().trim().isEmpty()){
            Gson gson = new Gson();
            Usuario usuario = gson.fromJson(respuestaAPI.getContenido(), Usuario.class);
            respuesta.put(Constantes.KEY_ERROR, false);
            respuesta.put(Constantes.KEY_OBJETO, usuario);
        } else {
            respuesta.put(Constantes.KEY_ERROR, true);
            switch(respuestaAPI.getCodigo()) {
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.put(Constantes.KEY_MENSAJE, Constantes.MSJ_ERROR_URL);
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.put(Constantes.KEY_MENSAJE, Constantes.MSJ_ERROR_PETICION);
                    break;
                default:
                    respuesta.put(Constantes.KEY_MENSAJE, "No se encontró el usuario o hubo un problema de conexión.");
            }
        }
        return respuesta;
    }

    // =========================================
    // AGREGAR USUARIO
    // =========================================
    public static Respuesta agregar(Usuario usuario) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "usuario/agregar";
        Gson gson = new Gson();
        String parametrosJSON = gson.toJson(usuario);
        
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, Constantes.PETICION_POST, parametrosJSON, Constantes.APPLICATION_JSON);
        
        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
        } else {
            respuesta.setError(true);
            switch(respuestaAPI.getCodigo()){
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                default:
                    respuesta.setMensaje("Lo sentimos, hay problemas para registrar el usuario en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }

    // =========================================
    // EDITAR USUARIO
    // =========================================
    public static Respuesta editar(Usuario usuario) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "usuario/editar";
        Gson gson = new Gson();
        String parametrosJSON = gson.toJson(usuario);
        
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, Constantes.PETICION_PUT, parametrosJSON, Constantes.APPLICATION_JSON);
        
        if(respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
        } else {
            respuesta.setError(true);
            switch(respuestaAPI.getCodigo()) {
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                default:
                    respuesta.setMensaje("Lo sentimos, hay problemas para editar el usuario en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }

    // =========================================
    // ELIMINAR USUARIO
    // =========================================
    public static Respuesta eliminar(int id) {
        Respuesta respuesta = new Respuesta();
        Gson gson = new Gson();
        String URL = Constantes.URL_WS + "usuario/eliminar/" + id;
        
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionSinBody(URL, Constantes.PETICION_DELETE);
        
        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
        } else {
            respuesta.setError(true);
            switch(respuestaAPI.getCodigo()) {
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                    break;
                default:
                    respuesta.setMensaje("Lo sentimos, hay problemas para eliminar el usuario en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }
    
    public static Respuesta cambiarPassword(int idUsuario, String passwordActual, String passwordNueva) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "usuario/cambiar-password";

        try {
            // Se codifican las contraseñas por si contienen caracteres especiales
            String parametros = "idUsuario=" + idUsuario +
                                "&passwordActual=" + java.net.URLEncoder.encode(passwordActual, "UTF-8") +
                                "&passwordNueva=" + java.net.URLEncoder.encode(passwordNueva, "UTF-8");

            RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, "PUT", parametros, "application/x-www-form-urlencoded");

            if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
                Gson gson = new Gson();
                respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
            } else {
                respuesta.setError(true);
                respuesta.setMensaje("Error en la petición para cambiar la contraseña.");
            }
        } catch (Exception e) {
            respuesta.setError(true);
            respuesta.setMensaje("Error al procesar la solicitud: " + e.getMessage());
        }

        return respuesta;
    }
}