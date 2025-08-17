//package com.practice.javapractice.main;
//
//import org.aopalliance.intercept.MethodInterceptor;
//import org.aopalliance.intercept.MethodInvocation;
//
//import java.lang.reflect.Method;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Objects;
//
//public class unittes implements MethodInterceptor {
//
//    public static ThreadLocal<HashMap<String, ArrayList<Objects>>> map = new ThreadLocal<>();
//    private HashMap<String,ConnectionDebugInfo> connectionDebugMap ;
//
//
//    public unittes(HashMap<String,ConnectionDebugInfo> connectionmap){
//        if (connectionmap==null){
//            throw new IllegalArgumentException("Exception");
//        }
//
//this.connectionDebugMap = connectionmap;
//    }
//
//    public Object invoke(MethodInvocation methodInvocation){
//        Method method = methodInvocation.getMethod();
//        Object toReturn = null;
//        String methodName = method.getName();
//        if (methodName.startsWith("CREae")){
//            toReturn = handleCreateStatement(toReturn,methodInvocation,"s1",s2);
//        }
//        return toReturn;
//    }
//    Object handleCreateStatement(Object a, MethodInvocation in, String s2, String s3){
//    return a;
//    }
//}
