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
import pojo.Tarea;
import utilidad.Constantes;

/**
 *
 * @author julia
 */
public class TareaImp {

    // =========================================
    // OBTENER TAREAS PENDIENTES POR USUARIO
    // =========================================
    public static HashMap<String, Object> obtenerPendientes(int usuarioId) {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "tarea/pendientes/" + usuarioId;
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);

        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Tarea>>(){}.getType();
            List<Tarea> tareas = gson.fromJson(respuestaAPI.getContenido(), tipoLista);
            respuesta.put(Constantes.KEY_ERROR, false);
            respuesta.put("tareas", tareas);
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
                    respuesta.put(Constantes.KEY_MENSAJE, "Lo sentimos, hay problemas para obtener las tareas pendientes en este momento, por favor intentelo más tarde.");
            } 
        }
        return respuesta;
    }

    // =========================================
    // OBTENER TAREAS TERMINADAS POR USUARIO
    // =========================================
    public static HashMap<String, Object> obtenerTerminadas(int usuarioId) {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "tarea/terminadas/" + usuarioId;
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);

        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Tarea>>(){}.getType();
            List<Tarea> tareas = gson.fromJson(respuestaAPI.getContenido(), tipoLista);
            respuesta.put(Constantes.KEY_ERROR, false);
            respuesta.put("tareas", tareas);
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
                    respuesta.put(Constantes.KEY_MENSAJE, "Lo sentimos, hay problemas para obtener las tareas terminadas en este momento, por favor intentelo más tarde.");
            } 
        }
        return respuesta;
    }

    // =========================================
    // OBTENER TAREA POR ID
    // =========================================
    public static HashMap<String, Object> obtenerPorId(int id) {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "tarea/obtener/" + id;
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);
        
        if(respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK && respuestaAPI.getContenido() != null && !respuestaAPI.getContenido().trim().isEmpty()){
            Gson gson = new Gson();
            Tarea tarea = gson.fromJson(respuestaAPI.getContenido(), Tarea.class);
            respuesta.put(Constantes.KEY_ERROR, false);
            respuesta.put(Constantes.KEY_OBJETO, tarea);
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
    // AGREGAR TAREA
    // =========================================
    public static Respuesta agregar(Tarea tarea) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "tarea/agregar";
        Gson gson = new Gson();
        String parametrosJSON = gson.toJson(tarea);
        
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
                    respuesta.setMensaje("Lo sentimos, hay problemas para agregar la tarea en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }

    // =========================================
    // EDITAR TAREA
    // =========================================
    public static Respuesta editar(Tarea tarea) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "tarea/editar";
        Gson gson = new Gson();
        String parametrosJSON = gson.toJson(tarea);
        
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
                    respuesta.setMensaje("Lo sentimos, hay problemas para editar la tarea en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }

    // =========================================
    // ELIMINAR TAREA
    // =========================================
    public static Respuesta eliminar(int id) {
        Respuesta respuesta = new Respuesta();
        Gson gson = new Gson();
        String URL = Constantes.URL_WS + "tarea/eliminar/" + id;
        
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
                    respuesta.setMensaje("Lo sentimos, hay problemas para eliminar la tarea en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }

    // =========================================
    // MARCAR TAREA COMO TERMINADA
    // =========================================
    public static Respuesta terminar(int id) {
        Respuesta respuesta = new Respuesta();
        Gson gson = new Gson();
        String URL = Constantes.URL_WS + "tarea/terminar/" + id;
 
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionSinBody(URL, Constantes.PETICION_PUT);
        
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
                    respuesta.setMensaje("Lo sentimos, hay problemas para marcar la tarea como terminada en este momento, por favor intentelo más tarde.");
            }
        }
        return respuesta;
    }
}