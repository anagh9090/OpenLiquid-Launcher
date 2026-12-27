package H;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class h extends f {

    /* renamed from: j, reason: collision with root package name */
    public final Class f1425j;

    /* renamed from: k, reason: collision with root package name */
    public final Constructor f1426k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f1427l;

    /* renamed from: m, reason: collision with root package name */
    public final Method f1428m;

    /* renamed from: n, reason: collision with root package name */
    public final Method f1429n;

    /* renamed from: o, reason: collision with root package name */
    public final Method f1430o;

    /* renamed from: p, reason: collision with root package name */
    public final Method f1431p;

    public h() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = h0(cls2);
            Class<?> cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = i0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f1425j = cls;
        this.f1426k = constructor;
        this.f1427l = method2;
        this.f1428m = method3;
        this.f1429n = method4;
        this.f1430o = method5;
        this.f1431p = method;
    }

    public static Method h0(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void c0(Object obj) {
        try {
            this.f1430o.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean d0(Context context, Object obj, String str, int i6, int i7, int i8, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f1427l.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface e0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f1425j, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f1431p.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean f0(Object obj) {
        try {
            return ((Boolean) this.f1429n.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object g0() {
        try {
            return this.f1426k.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method i0(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // H.f, com.bumptech.glide.e
    public final Typeface t(Context context, G.f fVar, Resources resources, int i6) {
        if (this.f1427l != null) {
            Object g02 = g0();
            if (g02 != null) {
                G.g[] gVarArr = fVar.f1221a;
                int length = gVarArr.length;
                int i7 = 0;
                while (i7 < length) {
                    G.g gVar = gVarArr[i7];
                    String str = gVar.f1222a;
                    FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(gVar.f1225d);
                    Context context2 = context;
                    if (!d0(context2, g02, str, gVar.e, gVar.f1223b, gVar.f1224c ? 1 : 0, fromFontVariationSettings)) {
                        c0(g02);
                        return null;
                    }
                    i7++;
                    context = context2;
                }
                if (f0(g02)) {
                    return e0(g02);
                }
            }
            return null;
        }
        return super.t(context, fVar, resources, i6);
    }

    @Override // H.f, com.bumptech.glide.e
    public final Typeface u(Context context, L.i[] iVarArr, int i6) {
        Typeface e02;
        boolean z5;
        if (iVarArr.length >= 1) {
            if (this.f1427l != null) {
                HashMap hashMap = new HashMap();
                for (L.i iVar : iVarArr) {
                    if (iVar.e == 0) {
                        Uri uri = iVar.f2035a;
                        if (!hashMap.containsKey(uri)) {
                            hashMap.put(uri, e2.e.D(context, uri));
                        }
                    }
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Object g02 = g0();
                if (g02 != null) {
                    boolean z6 = false;
                    for (L.i iVar2 : iVarArr) {
                        ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(iVar2.f2035a);
                        if (byteBuffer != null) {
                            try {
                                z5 = ((Boolean) this.f1428m.invoke(g02, byteBuffer, Integer.valueOf(iVar2.f2036b), null, Integer.valueOf(iVar2.f2037c), Integer.valueOf(iVar2.f2038d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                z5 = false;
                            }
                            if (!z5) {
                                c0(g02);
                                return null;
                            }
                            z6 = true;
                        }
                    }
                    if (!z6) {
                        c0(g02);
                        return null;
                    }
                    if (f0(g02) && (e02 = e0(g02)) != null) {
                        return Typeface.create(e02, i6);
                    }
                }
            } else {
                L.i F4 = F(iVarArr, i6);
                try {
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(F4.f2035a, "r", null);
                    if (openFileDescriptor == null) {
                        if (openFileDescriptor != null) {
                            openFileDescriptor.close();
                            return null;
                        }
                    } else {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(F4.f2037c).setItalic(F4.f2038d).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return null;
    }

    @Override // com.bumptech.glide.e
    public final Typeface x(Context context, Resources resources, int i6, String str, int i7) {
        if (this.f1427l != null) {
            Object g02 = g0();
            if (g02 != null) {
                if (!d0(context, g02, str, 0, -1, -1, null)) {
                    c0(g02);
                    return null;
                }
                if (f0(g02)) {
                    return e0(g02);
                }
            }
            return null;
        }
        return super.x(context, resources, i6, str, i7);
    }
}
