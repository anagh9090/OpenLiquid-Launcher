package G;

import B3.t;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import com.luutinhit.launcher6.s3;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f1239a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f1240b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f1241c = new Object();

    public static void a(k kVar, int i6, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f1241c) {
            try {
                WeakHashMap weakHashMap = f1240b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(kVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(kVar, sparseArray);
                }
                sparseArray.append(i6, new j(colorStateList, kVar.f1234a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface b(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return c(context, i6, new TypedValue(), 0, null, false, false);
    }

    public static Typeface c(Context context, int i6, TypedValue typedValue, int i7, b bVar, boolean z5, boolean z6) {
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            Typeface typeface = null;
            if (!charSequence2.startsWith("res/")) {
                if (bVar != null) {
                    bVar.a(-3);
                }
            } else {
                int i8 = typedValue.assetCookie;
                s3 s3Var = H.e.f1419b;
                Typeface typeface2 = (Typeface) s3Var.h(H.e.b(resources, i6, charSequence2, i8, i7));
                if (typeface2 != null) {
                    if (bVar != null) {
                        new Handler(Looper.getMainLooper()).post(new t(1, bVar, typeface2));
                    }
                    typeface = typeface2;
                } else if (!z6) {
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            e k5 = b.k(resources.getXml(i6), resources);
                            if (k5 == null) {
                                if (bVar != null) {
                                    bVar.a(-3);
                                }
                            } else {
                                typeface = H.e.a(context, k5, resources, i6, charSequence2, typedValue.assetCookie, i7, bVar, z5);
                            }
                        } else {
                            int i9 = typedValue.assetCookie;
                            Typeface x2 = H.e.f1418a.x(context, resources, i6, charSequence2, i7);
                            if (x2 != null) {
                                s3Var.p(H.e.b(resources, i6, charSequence2, i9, i7), x2);
                            }
                            if (bVar != null) {
                                if (x2 != null) {
                                    new Handler(Looper.getMainLooper()).post(new t(1, bVar, x2));
                                } else {
                                    bVar.a(-3);
                                }
                            }
                            typeface = x2;
                        }
                    } catch (IOException | XmlPullParserException unused) {
                        if (bVar != null) {
                            bVar.a(-3);
                        }
                    }
                }
            }
            if (typeface == null && bVar == null && !z6) {
                throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i6) + " could not be retrieved.");
            }
            return typeface;
        }
        throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i6) + "\" (" + Integer.toHexString(i6) + ") is not a Font: " + typedValue);
    }
}
