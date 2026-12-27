package H;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import r.C2044j;

/* loaded from: classes.dex */
public final class g extends com.bumptech.glide.e {
    public static final Class e;

    /* renamed from: f, reason: collision with root package name */
    public static final Constructor f1423f;
    public static final Method g;

    /* renamed from: h, reason: collision with root package name */
    public static final Method f1424h;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f1423f = constructor;
        e = cls;
        g = method2;
        f1424h = method;
    }

    public static boolean a0(Object obj, ByteBuffer byteBuffer, int i6, int i7, boolean z5) {
        try {
            return ((Boolean) g.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface b0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) e, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f1424h.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068 A[SYNTHETIC] */
    @Override // com.bumptech.glide.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface t(Context context, G.f fVar, Resources resources, int i6) {
        Object obj;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = f1423f.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            for (G.g gVar : fVar.f1221a) {
                int i7 = gVar.f1226f;
                File w5 = e2.e.w(context);
                if (w5 != null) {
                    try {
                        if (e2.e.i(w5, resources, i7)) {
                            try {
                                fileInputStream = new FileInputStream(w5);
                            } catch (IOException unused2) {
                                mappedByteBuffer = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                if (mappedByteBuffer == null) {
                                    if (a0(obj, mappedByteBuffer, gVar.e, gVar.f1223b, gVar.f1224c)) {
                                    }
                                }
                            } finally {
                                break;
                            }
                        }
                    } finally {
                        w5.delete();
                    }
                }
                mappedByteBuffer = null;
                if (mappedByteBuffer == null) {
                }
            }
            return b0(obj);
        }
        return null;
    }

    @Override // com.bumptech.glide.e
    public final Typeface u(Context context, L.i[] iVarArr, int i6) {
        Object obj;
        try {
            obj = f1423f.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            int i7 = 0;
            C2044j c2044j = new C2044j(0);
            int length = iVarArr.length;
            while (true) {
                if (i7 < length) {
                    L.i iVar = iVarArr[i7];
                    Uri uri = iVar.f2035a;
                    ByteBuffer byteBuffer = (ByteBuffer) c2044j.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = e2.e.D(context, uri);
                        c2044j.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null) {
                        break;
                    }
                    if (!a0(obj, byteBuffer, iVar.f2036b, iVar.f2037c, iVar.f2038d)) {
                        break;
                    }
                    i7++;
                } else {
                    Typeface b02 = b0(obj);
                    if (b02 != null) {
                        return Typeface.create(b02, i6);
                    }
                }
            }
        }
        return null;
    }
}
