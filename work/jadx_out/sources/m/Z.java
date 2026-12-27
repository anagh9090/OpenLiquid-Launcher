package m;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f22480a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f22481b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f22482c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f22483d;
    public static final Field e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f22484f;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z5;
        Class<?> cls;
        try {
            cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField("left");
            } catch (ClassNotFoundException unused) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z5 = false;
                if (!z5) {
                }
            } catch (NoSuchFieldException unused2) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z5 = false;
                if (!z5) {
                }
            } catch (NoSuchMethodException unused3) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z5 = false;
                if (!z5) {
                }
            }
        } catch (ClassNotFoundException unused4) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused5) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused6) {
            method = null;
            field = null;
        }
        try {
            field2 = cls.getField("top");
            try {
                field3 = cls.getField("right");
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused7) {
                field3 = null;
            }
            try {
                field4 = cls.getField("bottom");
                z5 = true;
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused8) {
                field4 = null;
                z5 = false;
                if (!z5) {
                }
            }
        } catch (ClassNotFoundException unused9) {
            field2 = null;
            field3 = field2;
            field4 = null;
            z5 = false;
            if (!z5) {
            }
        } catch (NoSuchFieldException unused10) {
            field2 = null;
            field3 = field2;
            field4 = null;
            z5 = false;
            if (!z5) {
            }
        } catch (NoSuchMethodException unused11) {
            field2 = null;
            field3 = field2;
            field4 = null;
            z5 = false;
            if (!z5) {
            }
        }
        if (!z5) {
            f22481b = method;
            f22482c = field;
            f22483d = field2;
            e = field3;
            f22484f = field4;
            f22480a = true;
            return;
        }
        f22481b = null;
        f22482c = null;
        f22483d = null;
        e = null;
        f22484f = null;
        f22480a = false;
    }
}
