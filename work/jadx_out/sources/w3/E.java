package w3;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.SparseArray;
import android.view.View;
import com.luutinhit.launcher6.c3;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f24559a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f24560b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public static final SparseArray f24561c;

    /* renamed from: d, reason: collision with root package name */
    public static final SparseArray f24562d;
    public static final SparseArray e;

    static {
        new SparseArray();
        new SparseArray();
        f24561c = new SparseArray();
        f24562d = new SparseArray();
        e = new SparseArray();
    }

    public static void a(int i6, View view) {
        RenderEffect d6;
        if (view != null && i6 > 0 && (d6 = d(f24559a, i6, Shader.TileMode.CLAMP)) != null) {
            view.setRenderEffect(d6);
        }
    }

    public static void b(int i6, View view) {
        Shader.TileMode tileMode;
        if (view != null && i6 > 0) {
            SparseArray sparseArray = f24560b;
            tileMode = Shader.TileMode.DECAL;
            RenderEffect d6 = d(sparseArray, i6, tileMode);
            if (d6 != null) {
                view.setRenderEffect(d6);
            }
        }
    }

    public static void c(View view) {
        if (view != null) {
            view.setRenderEffect(null);
        }
    }

    public static RenderEffect d(SparseArray sparseArray, int i6, Shader.TileMode tileMode) {
        RenderEffect createBlurEffect;
        RenderEffect createColorFilterEffect;
        if (i6 <= 0) {
            return null;
        }
        RenderEffect g = c3.g(sparseArray.get(i6));
        if (g == null) {
            float f6 = i6;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(Color.argb(Math.round((f6 / 24.0f) * 0.25f * 255.0f), 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
            float max = Math.max(1.0f, f6 * 1.0f);
            createBlurEffect = RenderEffect.createBlurEffect(max, max, tileMode);
            createColorFilterEffect = RenderEffect.createColorFilterEffect(porterDuffColorFilter, createBlurEffect);
            sparseArray.put(i6, createColorFilterEffect);
            return createColorFilterEffect;
        }
        return g;
    }

    public static RenderEffect e(SparseArray sparseArray, int i6, float f6, Shader.TileMode tileMode) {
        RenderEffect createBlurEffect;
        if (i6 <= 0) {
            return null;
        }
        RenderEffect g = c3.g(sparseArray.get(i6));
        if (g == null) {
            float max = Math.max(1.0f, i6 * f6);
            createBlurEffect = RenderEffect.createBlurEffect(max, max, tileMode);
            sparseArray.put(i6, createBlurEffect);
            return createBlurEffect;
        }
        return g;
    }
}
