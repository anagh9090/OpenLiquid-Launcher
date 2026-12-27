package f3;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f21365a = new byte[0];

    public static String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i6 = 0; i6 < str.length(); i6++) {
            char charAt = str.charAt(i6);
            if (i6 == 0) {
                stringBuffer.append(Character.toLowerCase(charAt));
            } else if (Character.isUpperCase(charAt)) {
                stringBuffer.append('_');
                stringBuffer.append(Character.toLowerCase(charAt));
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    public static void b(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        int length;
        int i6 = 8;
        if (obj != null) {
            if (obj instanceof AbstractC1743d) {
                int length2 = stringBuffer.length();
                if (str != null) {
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(a(str));
                    stringBuffer2.append(" <\n");
                    stringBuffer.append("  ");
                }
                Class<?> cls = obj.getClass();
                Field[] fields = cls.getFields();
                int length3 = fields.length;
                int i7 = 0;
                while (i7 < length3) {
                    Field field = fields[i7];
                    int modifiers = field.getModifiers();
                    String name = field.getName();
                    if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & i6) != i6 && !name.startsWith("_") && !name.endsWith("_")) {
                        Class<?> type = field.getType();
                        Object obj2 = field.get(obj);
                        if (type.isArray()) {
                            if (type.getComponentType() == Byte.TYPE) {
                                b(name, obj2, stringBuffer, stringBuffer2);
                            } else {
                                if (obj2 == null) {
                                    length = 0;
                                } else {
                                    length = Array.getLength(obj2);
                                }
                                for (int i8 = 0; i8 < length; i8++) {
                                    b(name, Array.get(obj2, i8), stringBuffer, stringBuffer2);
                                }
                            }
                        } else {
                            b(name, obj2, stringBuffer, stringBuffer2);
                        }
                    }
                    i7++;
                    i6 = 8;
                }
                for (Method method : cls.getMethods()) {
                    String name2 = method.getName();
                    if (name2.startsWith("set")) {
                        String substring = name2.substring(3);
                        try {
                            if (((Boolean) cls.getMethod("has" + substring, null).invoke(obj, null)).booleanValue()) {
                                b(substring, cls.getMethod("get" + substring, null).invoke(obj, null), stringBuffer, stringBuffer2);
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                    }
                }
                if (str != null) {
                    stringBuffer.setLength(length2);
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(">\n");
                    return;
                }
                return;
            }
            if (obj instanceof Map) {
                String a6 = a(str);
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(a6);
                    stringBuffer2.append(" <\n");
                    int length4 = stringBuffer.length();
                    stringBuffer.append("  ");
                    b("key", entry.getKey(), stringBuffer, stringBuffer2);
                    b("value", entry.getValue(), stringBuffer, stringBuffer2);
                    stringBuffer.setLength(length4);
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(">\n");
                }
                return;
            }
            String a7 = a(str);
            stringBuffer2.append(stringBuffer);
            stringBuffer2.append(a7);
            stringBuffer2.append(": ");
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!str2.startsWith("http") && str2.length() > 200) {
                    str2 = str2.substring(0, 200) + "[...]";
                }
                int length5 = str2.length();
                StringBuilder sb = new StringBuilder(length5);
                for (int i9 = 0; i9 < length5; i9++) {
                    char charAt = str2.charAt(i9);
                    if (charAt >= ' ' && charAt <= '~' && charAt != '\"' && charAt != '\'') {
                        sb.append(charAt);
                    } else {
                        sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
                    }
                }
                String sb2 = sb.toString();
                stringBuffer2.append("\"");
                stringBuffer2.append(sb2);
                stringBuffer2.append("\"");
            } else if (obj instanceof byte[]) {
                stringBuffer2.append('\"');
                for (byte b2 : (byte[]) obj) {
                    int i10 = b2 & 255;
                    if (i10 != 92 && i10 != 34) {
                        if (i10 >= 32 && i10 < 127) {
                            stringBuffer2.append((char) i10);
                        } else {
                            stringBuffer2.append(String.format("\\%03o", Integer.valueOf(i10)));
                        }
                    } else {
                        stringBuffer2.append('\\');
                        stringBuffer2.append((char) i10);
                    }
                }
                stringBuffer2.append('\"');
            } else {
                stringBuffer2.append(obj);
            }
            stringBuffer2.append("\n");
        }
    }
}
