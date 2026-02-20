package com.test1;

public class TableDumpResultHandlerMetadata {
	private Integer metadataId;
	private String metadataOwner;
	private boolean activeAccount;
	private Integer metadataTypeId;
	private String metadataType;
	private String metadataStatus;
	private Integer metadataDescription;
	private Integer changeOwnId;
	private String ownedByRoot;
	private Integer workerQueueId;
	private String workerQueueName;
	private String status;
	private String masterQueue;

	public TableDumpResultHandlerMetadata() {

	}

	public TableDumpResultHandlerMetadata(Integer metadataId, String metadataOwner, boolean activeAccount,
			Integer metadataTypeId, String metadataType, String metadataStatus, Integer metadataDescription,
			Integer changeOwnId, String ownedByRoot, Integer workerQueueId, String workerQueueName, String status,
			String masterQueue) {
		super();
		this.metadataId = metadataId;
		this.metadataOwner = metadataOwner;
		this.activeAccount = activeAccount;
		this.metadataTypeId = metadataTypeId;
		this.metadataType = metadataType;
		this.metadataStatus = metadataStatus;
		this.metadataDescription = metadataDescription;
		this.changeOwnId = changeOwnId;
		this.ownedByRoot = ownedByRoot;
		this.workerQueueId = workerQueueId;
		this.workerQueueName = workerQueueName;
		this.status = status;
		this.masterQueue = masterQueue;
	}

	public Integer getMetadataId() {
		return metadataId;
	}

	public void setMetadataId(Integer metadataId) {
		this.metadataId = metadataId;
	}

	public String getMetadataOwner() {
		return metadataOwner;
	}

	public void setMetadataOwner(String metadataOwner) {
		this.metadataOwner = metadataOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getMetadataTypeId() {
		return metadataTypeId;
	}

	public void setMetadataTypeId(Integer metadataTypeId) {
		this.metadataTypeId = metadataTypeId;
	}

	public String getMetadataType() {
		return metadataType;
	}

	public void setMetadataType(String metadataType) {
		this.metadataType = metadataType;
	}

	public String getMetadataStatus() {
		return metadataStatus;
	}

	public void setMetadataStatus(String metadataStatus) {
		this.metadataStatus = metadataStatus;
	}

	public Integer getMetadataDescription() {
		return metadataDescription;
	}

	public void setMetadataDescription(Integer metadataDescription) {
		this.metadataDescription = metadataDescription;
	}

	public Integer getChangeOwnId() {
		return changeOwnId;
	}

	public void setChangeOwnId(Integer changeOwnId) {
		this.changeOwnId = changeOwnId;
	}

	public String getOwnedByRoot() {
		return ownedByRoot;
	}

	public void setOwnedByRoot(String ownedByRoot) {
		this.ownedByRoot = ownedByRoot;
	}

	public Integer getWorkerQueueId() {
		return workerQueueId;
	}

	public void setWorkerQueueId(Integer workerQueueId) {
		this.workerQueueId = workerQueueId;
	}

	public String getWorkerQueueName() {
		return workerQueueName;
	}

	public void setWorkerQueueName(String workerQueueName) {
		this.workerQueueName = workerQueueName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMasterQueue() {
		return masterQueue;
	}

	public void setMasterQueue(String masterQueue) {
		this.masterQueue = masterQueue;
	}

}
