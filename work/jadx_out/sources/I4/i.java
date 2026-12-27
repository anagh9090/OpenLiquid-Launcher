package I4;

/* loaded from: classes.dex */
public final class i {
    public static String a(c cVar) {
        String obj = cVar.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
