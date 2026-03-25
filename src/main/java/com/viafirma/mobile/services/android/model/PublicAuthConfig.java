package com.viafirma.mobile.services.android.model;


import com.wordnik.swagger.annotations.*;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;


@ApiModel(description = "")
public class PublicAuthConfig  implements Serializable {
  
  @SerializedName("token")
  private String token = null;
  @SerializedName("apiSecurityType")
  private String apiSecurityType = null;
  @SerializedName("apiUrl")
  private String apiUrl = null;
  @SerializedName("oauthAuthPath")
  private String oauthAuthPath = null;
  @SerializedName("oauthTokenPath")
  private String oauthTokenPath = null;
  @SerializedName("oauthAuthority")
  private String oauthAuthority = null;
  @SerializedName("documentsHost")
  private String documentsHost = null;
  @SerializedName("loginBackground")
  private String loginBackground = null;
  @SerializedName("loginDisabled")
  private Boolean loginDisabled = Boolean.FALSE;
  @SerializedName("logo")
  private String logo = null;
  @SerializedName("mainColor")
  private String mainColor = null;
  @SerializedName("mainNegativeColor")
  private String mainNegativeColor = null;
  @SerializedName("darkColor")
  private String darkColor = null;
  @SerializedName("apiEditable")
  private Boolean apiEditable = Boolean.FALSE;
  @SerializedName("termsUrl")
  private String termsUrl = null;
  @SerializedName("backendVersion")
  private String backendVersion = null;
  @SerializedName("editableURL")
  private Boolean editableURL = Boolean.FALSE;
  @SerializedName("forceUpdate")
  private Boolean forceUpdate = Boolean.FALSE;

  
  /**
   * Application token
   **/
  @ApiModelProperty(required = false, value = "Application token")
  public String getToken() {
    return token;
  }
  public void setToken(String token) {
    this.token = token;
  }

  
  /**
   * Authentication type required by the application
   **/
  @ApiModelProperty(required = false, value = "Authentication type required by the application")
  public String getApiSecurityType() {
    return apiSecurityType;
  }
  public void setApiSecurityType(String apiSecurityType) {
    this.apiSecurityType = apiSecurityType;
  }

  
  /**
   * Public API base URL
   **/
  @ApiModelProperty(required = false, value = "Public API base URL")
  public String getApiUrl() {
    return apiUrl;
  }
  public void setApiUrl(String apiUrl) {
    this.apiUrl = apiUrl;
  }

  
  /**
   * OAuth2 authorization endpoint path
   **/
  @ApiModelProperty(required = false, value = "OAuth2 authorization endpoint path")
  public String getOauthAuthPath() {
    return oauthAuthPath;
  }
  public void setOauthAuthPath(String oauthAuthPath) {
    this.oauthAuthPath = oauthAuthPath;
  }

  
  /**
   * OAuth2 token endpoint path
   **/
  @ApiModelProperty(required = false, value = "OAuth2 token endpoint path")
  public String getOauthTokenPath() {
    return oauthTokenPath;
  }
  public void setOauthTokenPath(String oauthTokenPath) {
    this.oauthTokenPath = oauthTokenPath;
  }

  
  /**
   * OAuth2 authority (base URL of the authorization server)
   **/
  @ApiModelProperty(required = false, value = "OAuth2 authority (base URL of the authorization server)")
  public String getOauthAuthority() {
    return oauthAuthority;
  }
  public void setOauthAuthority(String oauthAuthority) {
    this.oauthAuthority = oauthAuthority;
  }

  
  /**
   * Documents service host URL
   **/
  @ApiModelProperty(required = false, value = "Documents service host URL")
  public String getDocumentsHost() {
    return documentsHost;
  }
  public void setDocumentsHost(String documentsHost) {
    this.documentsHost = documentsHost;
  }

  
  /**
   * Login screen background color
   **/
  @ApiModelProperty(required = false, value = "Login screen background color")
  public String getLoginBackground() {
    return loginBackground;
  }
  public void setLoginBackground(String loginBackground) {
    this.loginBackground = loginBackground;
  }

  
  /**
   * Whether login is disabled
   **/
  @ApiModelProperty(required = false, value = "Whether login is disabled")
  public Boolean getLoginDisabled() {
    return loginDisabled;
  }
  public void setLoginDisabled(Boolean loginDisabled) {
    this.loginDisabled = loginDisabled;
  }

  
  /**
   * Application logo filename (raw value, not a URL)
   **/
  @ApiModelProperty(required = false, value = "Application logo filename (raw value, not a URL)")
  public String getLogo() {
    return logo;
  }
  public void setLogo(String logo) {
    this.logo = logo;
  }

  
  /**
   * Main brand color
   **/
  @ApiModelProperty(required = false, value = "Main brand color")
  public String getMainColor() {
    return mainColor;
  }
  public void setMainColor(String mainColor) {
    this.mainColor = mainColor;
  }

  
  /**
   * Main negative (contrast) brand color
   **/
  @ApiModelProperty(required = false, value = "Main negative (contrast) brand color")
  public String getMainNegativeColor() {
    return mainNegativeColor;
  }
  public void setMainNegativeColor(String mainNegativeColor) {
    this.mainNegativeColor = mainNegativeColor;
  }

  
  /**
   * Dark brand color
   **/
  @ApiModelProperty(required = false, value = "Dark brand color")
  public String getDarkColor() {
    return darkColor;
  }
  public void setDarkColor(String darkColor) {
    this.darkColor = darkColor;
  }

  
  /**
   * Whether the API URL is editable by the user
   **/
  @ApiModelProperty(required = false, value = "Whether the API URL is editable by the user")
  public Boolean getApiEditable() {
    return apiEditable;
  }
  public void setApiEditable(Boolean apiEditable) {
    this.apiEditable = apiEditable;
  }

  
  /**
   * Terms and conditions URL
   **/
  @ApiModelProperty(required = false, value = "Terms and conditions URL")
  public String getTermsUrl() {
    return termsUrl;
  }
  public void setTermsUrl(String termsUrl) {
    this.termsUrl = termsUrl;
  }

  
  /**
   * Backend version string
   **/
  @ApiModelProperty(required = false, value = "Backend version string")
  public String getBackendVersion() {
    return backendVersion;
  }
  public void setBackendVersion(String backendVersion) {
    this.backendVersion = backendVersion;
  }

  
  /**
   * Whether the backend URL is editable (deprecated since v3.1)
   **/
  @ApiModelProperty(required = false, value = "Whether the backend URL is editable (deprecated since v3.1)")
  public Boolean getEditableURL() {
    return editableURL;
  }
  public void setEditableURL(Boolean editableURL) {
    this.editableURL = editableURL;
  }

  
  /**
   * Whether the most recent app version requires a forced update
   **/
  @ApiModelProperty(required = false, value = "Whether the most recent app version requires a forced update")
  public Boolean getForceUpdate() {
    return forceUpdate;
  }
  public void setForceUpdate(Boolean forceUpdate) {
    this.forceUpdate = forceUpdate;
  }

  

  @Override
  public String toString()  {
    StringBuilder sb = new StringBuilder();
    sb.append("class PublicAuthConfig {\n");
    
    sb.append("  token: ").append(token).append("\n");
    sb.append("  apiSecurityType: ").append(apiSecurityType).append("\n");
    sb.append("  apiUrl: ").append(apiUrl).append("\n");
    sb.append("  oauthAuthPath: ").append(oauthAuthPath).append("\n");
    sb.append("  oauthTokenPath: ").append(oauthTokenPath).append("\n");
    sb.append("  oauthAuthority: ").append(oauthAuthority).append("\n");
    sb.append("  documentsHost: ").append(documentsHost).append("\n");
    sb.append("  loginBackground: ").append(loginBackground).append("\n");
    sb.append("  loginDisabled: ").append(loginDisabled).append("\n");
    sb.append("  logo: ").append(logo).append("\n");
    sb.append("  mainColor: ").append(mainColor).append("\n");
    sb.append("  mainNegativeColor: ").append(mainNegativeColor).append("\n");
    sb.append("  darkColor: ").append(darkColor).append("\n");
    sb.append("  apiEditable: ").append(apiEditable).append("\n");
    sb.append("  termsUrl: ").append(termsUrl).append("\n");
    sb.append("  backendVersion: ").append(backendVersion).append("\n");
    sb.append("  editableURL: ").append(editableURL).append("\n");
    sb.append("  forceUpdate: ").append(forceUpdate).append("\n");
    sb.append("}\n");
    return sb.toString();
  }
}
