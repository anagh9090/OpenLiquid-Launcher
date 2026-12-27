package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.ads.cB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0509cB {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f11612a;

    static {
        char[] cArr = new char[80];
        f11612a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i6, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i6, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i6, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i7 = 1; i7 < str.length(); i7++) {
                char charAt = str.charAt(i7);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C1208sA c1208sA = AbstractC1296uA.f14710l;
            sb.append(At.h(new C1208sA(((String) obj).getBytes(RA.f9955a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1296uA) {
            sb.append(": \"");
            sb.append(At.h((AbstractC1296uA) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof JA) {
            sb.append(" {");
            c((JA) obj, sb, i6 + 2);
            sb.append("\n");
            b(i6, sb);
            sb.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            int i8 = i6 + 2;
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            a(sb, i8, "key", entry.getKey());
            a(sb, i8, "value", entry.getValue());
            sb.append("\n");
            b(i6, sb);
            sb.append("}");
            return;
        }
        sb.append(": ");
        sb.append(obj);
    }

    public static void b(int i6, StringBuilder sb) {
        while (i6 > 0) {
            int i7 = 80;
            if (i6 <= 80) {
                i7 = i6;
            }
            sb.append(f11612a, 0, i7);
            i6 -= i7;
        }
    }

    public static void c(JA ja, StringBuilder sb, int i6) {
        int i7;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = ja.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i8 = 0;
        while (true) {
            i7 = 3;
            if (i8 >= length) {
                break;
            }
            Method method3 = declaredMethods[i8];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i8++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i7);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null) {
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i6, substring.substring(0, substring.length() - 4), JA.j(method2, ja, new Object[0]));
                    i7 = 3;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i6, substring.substring(0, substring.length() - 3), JA.j(method, ja, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object j6 = JA.j(method4, ja, new Object[0]);
                    if (method5 == null) {
                        if (j6 instanceof Boolean) {
                            if (!((Boolean) j6).booleanValue()) {
                            }
                            a(sb, i6, substring, j6);
                        } else if (j6 instanceof Integer) {
                            if (((Integer) j6).intValue() == 0) {
                            }
                            a(sb, i6, substring, j6);
                        } else if (j6 instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) j6).floatValue()) == 0) {
                            }
                            a(sb, i6, substring, j6);
                        } else if (j6 instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) j6).doubleValue()) == 0) {
                            }
                            a(sb, i6, substring, j6);
                        } else {
                            if (j6 instanceof String) {
                                equals = j6.equals("");
                            } else if (j6 instanceof AbstractC1296uA) {
                                equals = j6.equals(AbstractC1296uA.f14710l);
                            } else if (j6 instanceof AbstractC0901lA) {
                                if (j6 == ((JA) ((JA) ((AbstractC0901lA) j6)).u(6, null))) {
                                }
                                a(sb, i6, substring, j6);
                            } else {
                                if ((j6 instanceof Enum) && ((Enum) j6).ordinal() == 0) {
                                }
                                a(sb, i6, substring, j6);
                            }
                            if (equals) {
                            }
                            a(sb, i6, substring, j6);
                        }
                    } else {
                        if (!((Boolean) JA.j(method5, ja, new Object[0])).booleanValue()) {
                        }
                        a(sb, i6, substring, j6);
                    }
                }
            }
            i7 = 3;
        }
        C1253tB c1253tB = ja.zzt;
        if (c1253tB != null) {
            for (int i9 = 0; i9 < c1253tB.f14232a; i9++) {
                a(sb, i6, String.valueOf(c1253tB.f14233b[i9] >>> 3), c1253tB.f14234c[i9]);
            }
        }
    }
}
