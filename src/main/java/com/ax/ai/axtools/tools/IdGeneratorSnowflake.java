package com.ax.ai.axtools.tools;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class IdGeneratorSnowflake {
    private static final long MAX_WORKER_ID = 31L;

    private long workedId = 0;
    private long datacenterId = 1;
    private SnowflakeIdWorker snowflake = new SnowflakeIdWorker(workedId, datacenterId);

    public IdGeneratorSnowflake() {
        init();
    }

    public void init(){
        workedId = resolveWorkerId();
        snowflake = new SnowflakeIdWorker(workedId, datacenterId);
        System.out.println("current workerId = " + workedId);
    }

    public synchronized long snowflakeId(){
        return snowflake.nextId();
    }

    /**
        自定义workId和dataId
     */
    public synchronized long snowflakeId(long workedId,long datacenterId){
        SnowflakeIdWorker snowflake = new SnowflakeIdWorker(workedId, datacenterId);
        return snowflake.nextId();
    }

    private long resolveWorkerId() {
        try {
            String hostAddress = InetAddress.getLocalHost().getHostAddress();
            return Math.floorMod(hostAddress.hashCode(), MAX_WORKER_ID + 1);
        } catch (UnknownHostException e) {
            return Math.floorMod(System.getProperty("user.name", "default").hashCode(), MAX_WORKER_ID + 1);
        }
    }

    public static void main(String[] args) {
        IdGeneratorSnowflake idGeneratorSnowflake = new IdGeneratorSnowflake();
        long l = idGeneratorSnowflake.snowflakeId();
        System.out.println("l = " + l);
    }
}
