package com.viafirma.mobile.services.android.api;

import com.viafirma.mobile.services.android.ApiException;
import com.viafirma.mobile.services.android.ApiInvoker;

import com.viafirma.mobile.services.android.model.*;

import java.util.*;

import com.viafirma.mobile.services.android.model.PublicAuthConfig;

import java.io.File;
import java.util.Map;
import java.util.HashMap;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class V3configApi {

  private static final V3configApi INSTANCE = new V3configApi();
  private V3configApi(){}
  public static V3configApi getInstance() {
    return INSTANCE;
  }
  
  
    
  public PublicAuthConfig getAuthConfig () throws ApiException {
    Object postBody = null;
    

    // create path and map variables
    String path = "/v3/config/auth".replaceAll("\\{format\\}","json");

    // query params
    Map<String, String> queryParams = new HashMap<String, String>();
    Map<String, String> headerParams = new HashMap<String, String>();
    Map<String, String> formParams = new HashMap<String, String>();

    
    
    String[] contentTypes = {
      
    };

    String contentType = contentTypes.length > 0 ? contentTypes[0] : "application/json";

    if(contentType.startsWith("multipart/form-data")) {
      boolean hasFields = false;
      MultipartBody.Builder mp = new MultipartBody.Builder();
      mp.setType(MultipartBody.FORM);
      
      if(hasFields)
        postBody = mp;
    }
    else {
      
    }

      String response = ApiInvoker.getInstance().invokeAPI(path, "GET", queryParams, postBody, headerParams, formParams, contentType);
      if(response != null){
        return (PublicAuthConfig) ApiInvoker.deserialize(response, "", PublicAuthConfig.class);
      } else {
        return null;
      }
    
  }
  
    
  public PublicAuthConfig getAuthConfigByApp (String appCode) throws ApiException {
    Object postBody = null;
    

    // create path and map variables
    String path = "/v3/config/auth/{appCode}".replaceAll("\\{format\\}","json")
      .replaceAll("\\{" + "appCode" + "\\}", ApiInvoker.getInstance().escapeString(appCode.toString()));

    // query params
    Map<String, String> queryParams = new HashMap<String, String>();
    Map<String, String> headerParams = new HashMap<String, String>();
    Map<String, String> formParams = new HashMap<String, String>();

    
    
    String[] contentTypes = {
      
    };

    String contentType = contentTypes.length > 0 ? contentTypes[0] : "application/json";

    if(contentType.startsWith("multipart/form-data")) {
      boolean hasFields = false;
      MultipartBody.Builder mp = new MultipartBody.Builder();
      mp.setType(MultipartBody.FORM);
      
      if(hasFields)
        postBody = mp;
    }
    else {
      
    }

      String response = ApiInvoker.getInstance().invokeAPI(path, "GET", queryParams, postBody, headerParams, formParams, contentType);
      if(response != null){
        return (PublicAuthConfig) ApiInvoker.deserialize(response, "", PublicAuthConfig.class);
      } else {
        return null;
      }
    
  }
  
}
