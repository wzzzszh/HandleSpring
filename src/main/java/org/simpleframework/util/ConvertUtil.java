package org.simpleframework.util;

public class ConvertUtil {
    public static Object primitiveNull(Class<?> type) {
        if(type == int.class || type == Integer.class) {
            return 0;
        }else if(type == long.class || type == Long.class) {
            return 0L;
        }else if(type == float.class || type == Float.class) {
            return 0.0F;
        }else if(type == double.class || type == Double.class) {
            return 0.0;
        }else if(type == boolean.class || type == Boolean.class) {
            return false;
        }else if(type == char.class || type == Character.class) {
            return '\0';
        }else if(type == String.class) {
            return "";
        }else if(type == Object.class) {
            return null;
        }else{
            return null;
        }
    }

    public static Object convert(String requestValue, Class<?> type) {
        if(isPrimitive(type)){
            if(ValidationUtil.isEmpty(requestValue)){
                return primitiveNull(type);
            }
            if(type == int.class || type == Integer.class) {
                return Integer.parseInt(requestValue);
            }else if(type == long.class || type == Long.class) {
                return Long.parseLong(requestValue);
            }else if(type == float.class || type == Float.class) {
                return Float.parseFloat(requestValue);
            }else if(type == double.class || type == Double.class) {
                return Double.parseDouble(requestValue);
            }else if(type == boolean.class || type == Boolean.class) {
                return Boolean.parseBoolean(requestValue);
            }else if(type == char.class || type == Character.class) {
                return requestValue.charAt(0);
            }else if(type == String.class) {
                return requestValue;
            }else{
                return requestValue;
            }
        }else {
            throw new RuntimeException("can not convert " + requestValue + " to " + type);
        }

    }

    private static boolean isPrimitive(Class<?> type) {
        return type.equals(int.class) || type.equals(Integer.class) ||
                type.equals(long.class) || type.equals(Long.class) ||
                type.equals(float.class) || type.equals(Float.class) ||
                type.equals(double.class) || type.equals(Double.class) ||
                type.equals(boolean.class) || type.equals(Boolean.class) ||
                type.equals(char.class) || type.equals(Character.class) ||
                type.equals(String.class) || type.equals(Object.class) ||
                type.equals(short.class) || type.equals(Short.class) ||
                type.equals(byte.class) || type.equals(Byte.class);
    }
}
