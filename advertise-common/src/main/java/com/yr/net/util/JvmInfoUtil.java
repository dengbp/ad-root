package com.yr.net.util;

import lombok.extern.slf4j.Slf4j;

import java.lang.management.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/**
 * @author dengbp
 * @ClassName JvmInfoUtil
 * @Description TODO
 * @date 2019/2/21 5:50 PM
 */
@Slf4j
public class JvmInfoUtil {
    static final long MB = 1024 * 1024;

    public static void print(){
        //打印垃圾回收信息
        log.info("===========打印垃圾回收信息==========");
        printGarbageCollectorInfo();
        //打印vm内存
        log.info("===========打印vm内存信息==========");
        printMemoryInfo();
        //打印vm各内存区信息
        log.info("===========打印vm各内存区信息==========");
        printMemoryPoolInfo();
        //打印线程信息
        log.info("===========打印线程==========");
        printThreadInfo();
    }

    /**
     * Description 打印系统信息
     * @Author dengbp
     * @return void
     **/
    private static void printOperatingSystemInfo(){
        OperatingSystemMXBean system = ManagementFactory.getOperatingSystemMXBean();
        //相当于System.getProperty("os.name").
        log.info("系统名称:"+system.getName());
        //相当于System.getProperty("os.version").
        log.info("系统版本:"+system.getVersion());
        //相当于System.getProperty("os.arch").
        log.info("操作系统的架构:"+system.getArch());
        //相当于 Runtime.availableProcessors()
        log.info("可用的内核数:"+system.getAvailableProcessors());

        if(isSunOsMBean(system)){
            long totalPhysicalMemory = getLongFromOperatingSystem(system,"getTotalPhysicalMemorySize");
            long freePhysicalMemory = getLongFromOperatingSystem(system, "getFreePhysicalMemorySize");
            long usedPhysicalMemorySize =totalPhysicalMemory - freePhysicalMemory;

            log.info("总物理内存(M):"+totalPhysicalMemory/MB);
            log.info("已用物理内存(M):"+usedPhysicalMemorySize/MB);
            log.info("剩余物理内存(M):"+freePhysicalMemory/MB);

            long  totalSwapSpaceSize = getLongFromOperatingSystem(system, "getTotalSwapSpaceSize");
            long freeSwapSpaceSize = getLongFromOperatingSystem(system, "getFreeSwapSpaceSize");
            long usedSwapSpaceSize = totalSwapSpaceSize - freeSwapSpaceSize;

            log.info("总交换空间(M):"+totalSwapSpaceSize/MB);
            log.info("已用交换空间(M):"+usedSwapSpaceSize/MB);
            log.info("剩余交换空间(M):"+freeSwapSpaceSize/MB);
        }
    }

    private static long getLongFromOperatingSystem(OperatingSystemMXBean operatingSystem, String methodName) {
        try {
            final Method method = operatingSystem.getClass().getMethod(methodName,
                    (Class<?>[]) null);
            method.setAccessible(true);
            return (Long) method.invoke(operatingSystem, (Object[]) null);
        } catch (final InvocationTargetException e) {
            if (e.getCause() instanceof Error) {
                throw (Error) e.getCause();
            } else if (e.getCause() instanceof RuntimeException) {
                throw (RuntimeException) e.getCause();
            }
            throw new IllegalStateException(e.getCause());
        } catch (final NoSuchMethodException e) {
            throw new IllegalArgumentException(e);
        } catch (final IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * Description 打印编译信息
     * @Author dengbp
     * @Date 5:53 PM 2019/2/21
     * @return void
     **/
    private static void printCompilationInfo(){
        CompilationMXBean compilation = ManagementFactory.getCompilationMXBean();
        log.info("JIT编译器名称："+compilation.getName());
        //判断jvm是否支持编译时间的监控
        if(compilation.isCompilationTimeMonitoringSupported()){
            log.info("总编译时间："+compilation.getTotalCompilationTime()+"秒");
        }
    }

    /**
     * Description 打印类加载信息
     * @Author dengbp
     * @Date 5:54 PM 2019/2/21
     * @return void
     **/
    private static void printClassLoadingInfo(){
        ClassLoadingMXBean classLoad= ManagementFactory.getClassLoadingMXBean();
        log.info("已加载类总数："+classLoad.getTotalLoadedClassCount());
        log.info("已加载当前类："+classLoad.getLoadedClassCount());
        log.info("已卸载类总数："+classLoad.getUnloadedClassCount());

    }

    /**
     * Description 打印运行时信息
     * @Author dengbp
     * @Date 5:54 PM 2019/2/21
     * @return void
     **/
    private static void printRuntimeInfo(){
        RuntimeMXBean runtime = ManagementFactory.getRuntimeMXBean();
        log.info("进程PID="+runtime.getName().split("@")[0]);
        log.info("jvm规范名称:"+runtime.getSpecName());
        log.info("jvm规范运营商:"+runtime.getSpecVendor());
        log.info("jvm规范版本:"+runtime.getSpecVersion());
        //返回虚拟机在毫秒内的开始时间。该方法返回了虚拟机启动时的近似时间
        log.info("jvm启动时间（毫秒）:"+runtime.getStartTime());
        //相当于System.getProperties
        log.info("获取System.properties:"+runtime.getSystemProperties());
        log.info("jvm正常运行时间（毫秒）:"+runtime.getUptime());
        //相当于System.getProperty("java.vm.name").
        log.info("jvm名称:"+runtime.getVmName());
        //相当于System.getProperty("java.vm.vendor").
        log.info("jvm运营商:"+runtime.getVmVendor());
        //相当于System.getProperty("java.vm.version").
        log.info("jvm实现版本:"+runtime.getVmVersion());
        List<String> args = runtime.getInputArguments();
        if(args != null && !args.isEmpty()){
            log.info("vm参数:");
            for(String arg : args){
                log.info(arg);
            }
        }
        log.info("类路径:"+runtime.getClassPath());
        log.info("引导类路径:"+runtime.getBootClassPath());
        log.info("库路径:"+runtime.getLibraryPath());
    }

    /**
     * Description 打印内存管理器信息
     * @Author dengbp
     * @Date 5:55 PM 2019/2/21
     * @return void
     **/
    private static void printMemoryManagerInfo(){
        List<MemoryManagerMXBean> managers = ManagementFactory.getMemoryManagerMXBeans();
        if(managers != null && !managers.isEmpty()){
            for(MemoryManagerMXBean manager : managers){
                log.info("vm内存管理器：名称="+manager.getName()+",管理的内存区="
                        + Arrays.deepToString(manager.getMemoryPoolNames())+",ObjectName="+manager.getObjectName());
            }
        }
    }

    /**
     * Description 打印垃圾回收信息
     * @Author dengbp
     * @Date 5:55 PM 2019/2/21
     * @return void
     **/
    private static void printGarbageCollectorInfo(){
        List<GarbageCollectorMXBean> garbages = ManagementFactory.getGarbageCollectorMXBeans();
        for(GarbageCollectorMXBean garbage : garbages){
            log.info("垃圾收集器：名称="+garbage.getName()+",收集="+garbage.getCollectionCount()+",总花费时间="
                    +garbage.getCollectionTime()+",内存区名称="+Arrays.deepToString(garbage.getMemoryPoolNames()));
        }
    }

    /**
     * Description 打印vm内存
     * @Author dengbp
     * @Date 5:55 PM 2019/2/21
     * @return void
     **/
    private static void printMemoryInfo(){
        MemoryMXBean memory = ManagementFactory.getMemoryMXBean();
        MemoryUsage headMemory = memory.getHeapMemoryUsage();
        log.info("head堆:");
        log.info(" 初始:{}M",headMemory.getInit()/MB);
        log.info(" 最大(上限){}M:",headMemory.getMax()/MB);
        log.info("    当前(已使用){}M:",headMemory.getUsed()/MB);
        log.info("    提交的内存(已申请){}M:",headMemory.getCommitted()/MB);
        log.info("    使用率:{}",headMemory.getUsed()*100/headMemory.getCommitted()+"%");

        log.info("non-head非堆:");
        MemoryUsage nonheadMemory = memory.getNonHeapMemoryUsage();
        log.info("    初始{}M:",nonheadMemory.getInit()/MB);
        log.info("    最大(上限){}M:",nonheadMemory.getMax()/MB);
        log.info("    当前(已使用){}M:",nonheadMemory.getUsed()/MB);
        log.info("    提交的内存(已申请){}M:",nonheadMemory.getCommitted()/MB);
        log.info("    使用率:{}",nonheadMemory.getUsed()*100/nonheadMemory.getCommitted()+"%");
    }

    /**
     * Description 打印vm各内存区信息
     * @Author dengbp
     * @Date 5:56 PM 2019/2/21
     * @return void
     **/
    private static void printMemoryPoolInfo(){
        List<MemoryPoolMXBean> pools = ManagementFactory.getMemoryPoolMXBeans();
        if(pools != null && !pools.isEmpty()){
            for(MemoryPoolMXBean pool : pools){
                //只打印一些各个内存区都有的属性，一些区的特殊属性，可看文档或百度
                //最大值，初始值，如果没有定义的话，返回-1，所以真正使用时，要注意
                log.info("vm内存区:" +
                        "名称="+pool.getName()+"," +
                        "所属内存管理者="+Arrays.deepToString(pool.getMemoryManagerNames())
                        +"," +
                        "ObjectName="+pool.getObjectName()+"," +
                        "初始大小="+pool.getUsage().getInit()/MB
                        +"M," +
                        "最大(上限)="+pool.getUsage().getMax()/MB
                        +"M," +
                        "已用大小="+pool.getUsage().getUsed()/MB
                        +"M," +
                        "已提交(已申请)="+pool.getUsage().getCommitted()/MB
                        +"M," +
                        "使用率="+(pool.getUsage().getUsed()*100/pool.getUsage().getCommitted())+"%");

            }
        }
    }

    /**
     * Description 打印线程信息
     * @Author dengbp
     * @Date 5:56 PM 2019/2/21
     * @return void
     **/
    private static void printThreadInfo(){
        ThreadMXBean thread = ManagementFactory.getThreadMXBean();
        log.info("活动的线程总数="+thread.getThreadCount());
        log.info("峰值="+thread.getPeakThreadCount());
        log.info("线程总数="+thread.getTotalStartedThreadCount());
        log.info("活动的守护线程（daemonThread）总数="+thread.getDaemonThreadCount());

        //检查是否有死锁的线程存在
        long[] deadlockedIds =  thread.findDeadlockedThreads();
        if(deadlockedIds != null && deadlockedIds.length > 0){
            ThreadInfo[] deadlockInfos = thread.getThreadInfo(deadlockedIds);
            log.info("死锁线程信息:");
            log.info("线程名称状态");
            for(ThreadInfo deadlockInfo : deadlockInfos){
                log.info(" "+deadlockInfo.getThreadName() +
                        " "+deadlockInfo.getThreadState() +
                        " "+deadlockInfo.getBlockedTime() +
                        " "+deadlockInfo.getWaitedTime() +
                        " "+deadlockInfo.getStackTrace().toString());
            }
        }
    }

    /**
     * Description 所有线程信息
     * @Author dengbp
     * @Date 6:15 PM 2019/2/21
     * @return void
     **/
    private static void threadDetail(){
        ThreadMXBean thread = ManagementFactory.getThreadMXBean();
        long[] threadIds = thread.getAllThreadIds();
        if(threadIds != null && threadIds.length > 0){
            ThreadInfo[] threadInfos = thread.getThreadInfo(threadIds);
            log.info("所有线程信息:");
            log.info("线程名称 状态 线程id");
            for(ThreadInfo threadInfo : threadInfos){
                log.info("        "+threadInfo.getThreadName()    +
                        "        "+threadInfo.getThreadState()  +
                        "        "+threadInfo.getThreadId());
            }
        }
    }

    private static boolean isSunOsMBean(OperatingSystemMXBean operatingSystem) {
        final String className = operatingSystem.getClass().getName();
        return "com.sun.management.OperatingSystem".equals(className)
                || "com.sun.management.UnixOperatingSystem".equals(className);
    }
}
