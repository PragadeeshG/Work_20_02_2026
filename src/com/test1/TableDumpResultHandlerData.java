package com.test1;

public class TableDumpResultHandlerData {
	private String tableDumpRecCode;
	private String tableDumpRecName;
	private String bashEnabled;
	private String taniumClient;
	private String shortDescription;
	private String multiTableDumpResultHandlerOption;
	private String tableDumpRecParams;
	private Integer watchServiceVersion;
	private String launchEnvironment;
	private String vmProperties;
	private String status;

	public TableDumpResultHandlerData() {

	}

	public TableDumpResultHandlerData(String tableDumpRecCode, String tableDumpRecName, String bashEnabled,
			String taniumClient, String shortDescription, String multiTableDumpResultHandlerOption,
			String tableDumpRecParams, Integer watchServiceVersion, String launchEnvironment, String vmProperties,
			String status) {
		super();
		this.tableDumpRecCode = tableDumpRecCode;
		this.tableDumpRecName = tableDumpRecName;
		this.bashEnabled = bashEnabled;
		this.taniumClient = taniumClient;
		this.shortDescription = shortDescription;
		this.multiTableDumpResultHandlerOption = multiTableDumpResultHandlerOption;
		this.tableDumpRecParams = tableDumpRecParams;
		this.watchServiceVersion = watchServiceVersion;
		this.launchEnvironment = launchEnvironment;
		this.vmProperties = vmProperties;
		this.status = status;
	}

	public String getTableDumpRecCode() {
		return tableDumpRecCode;
	}

	public void setTableDumpRecCode(String tableDumpRecCode) {
		this.tableDumpRecCode = tableDumpRecCode;
	}

	public String getTableDumpRecName() {
		return tableDumpRecName;
	}

	public void setTableDumpRecName(String tableDumpRecName) {
		this.tableDumpRecName = tableDumpRecName;
	}

	public String getBashEnabled() {
		return bashEnabled;
	}

	public void setBashEnabled(String bashEnabled) {
		this.bashEnabled = bashEnabled;
	}

	public String getTaniumClient() {
		return taniumClient;
	}

	public void setTaniumClient(String taniumClient) {
		this.taniumClient = taniumClient;
	}

	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public String getMultiTableDumpResultHandlerOption() {
		return multiTableDumpResultHandlerOption;
	}

	public void setMultiTableDumpResultHandlerOption(String multiTableDumpResultHandlerOption) {
		this.multiTableDumpResultHandlerOption = multiTableDumpResultHandlerOption;
	}

	public String getTableDumpRecParams() {
		return tableDumpRecParams;
	}

	public void setTableDumpRecParams(String tableDumpRecParams) {
		this.tableDumpRecParams = tableDumpRecParams;
	}

	public Integer getWatchServiceVersion() {
		return watchServiceVersion;
	}

	public void setWatchServiceVersion(Integer watchServiceVersion) {
		this.watchServiceVersion = watchServiceVersion;
	}

	public String getLaunchEnvironment() {
		return launchEnvironment;
	}

	public void setLaunchEnvironment(String launchEnvironment) {
		this.launchEnvironment = launchEnvironment;
	}

	public String getVmProperties() {
		return vmProperties;
	}

	public void setVmProperties(String vmProperties) {
		this.vmProperties = vmProperties;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
