package m3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: m3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1957e {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f22836a;

    /* renamed from: b, reason: collision with root package name */
    public x f22837b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f22838c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f22839d = false;
    public boolean e = true;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f22840f = new ArrayList();
    public final int[] g = new int[2];

    /* renamed from: h, reason: collision with root package name */
    public int f22841h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f22842i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f22843j = 0;

    public C1957e(boolean z5) {
        this.f22838c = z5;
    }

    public final void a() {
        Bitmap bitmap;
        if (Build.VERSION.SDK_INT < 33 && this.f22837b != null && (bitmap = this.f22836a) != null && !bitmap.isRecycled()) {
            if (this.e || !this.f22837b.c()) {
                this.f22837b.e(this.f22836a);
                this.e = false;
            }
        }
    }

    public final void b(int[] iArr) {
        int[] iArr2 = this.g;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
    }

    public final x c() {
        x b2;
        if (this.f22837b == null) {
            if (this.f22838c) {
                b2 = new x();
            } else {
                b2 = x.b();
            }
            this.f22837b = b2;
        }
        this.f22839d = true;
        a();
        return this.f22837b;
    }

    public final void d(LiquidGlassView liquidGlassView) {
        x b2;
        if (liquidGlassView != null) {
            if (liquidGlassView.getRenderer() instanceof y) {
                this.f22839d = true;
                if (this.f22837b == null) {
                    if (this.f22838c) {
                        b2 = new x();
                    } else {
                        b2 = x.b();
                    }
                    this.f22837b = b2;
                }
                a();
            }
            ArrayList arrayList = this.f22840f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == null) {
                    it.remove();
                }
            }
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                if (((WeakReference) obj).get() == liquidGlassView) {
                    return;
                }
            }
            arrayList.add(new WeakReference(liquidGlassView));
        }
    }

    public final void e(boolean z5) {
        x xVar;
        this.f22840f.clear();
        boolean z6 = this.f22838c;
        if ((z6 || z5) && (xVar = this.f22837b) != null) {
            xVar.d();
            if (z6) {
                this.f22837b = null;
            }
        }
        this.f22839d = false;
        this.e = true;
        this.f22836a = null;
        this.f22843j = 0;
    }

    public final void f(Bitmap bitmap, int i6, int i7, int i8, int i9) {
        int i10;
        boolean z5;
        Bitmap bitmap2;
        x xVar;
        int i11 = 0;
        int max = Math.max(0, i8);
        int max2 = Math.max(0, i9);
        if (bitmap != null && !bitmap.isRecycled()) {
            i10 = bitmap.getGenerationId();
        } else {
            i10 = 0;
        }
        Bitmap bitmap3 = this.f22836a;
        int[] iArr = this.g;
        if (bitmap3 != bitmap || this.f22843j != i10 || iArr[0] != i6 || iArr[1] != i7 || this.f22841h != max || this.f22842i != max2) {
            if (bitmap3 == bitmap && this.f22843j == i10) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (bitmap3 != bitmap) {
                this.f22836a = bitmap;
                if (bitmap != null && !bitmap.isRecycled() && bitmap.isMutable()) {
                    new Canvas(bitmap);
                }
            }
            iArr[0] = i6;
            iArr[1] = i7;
            this.f22841h = max;
            this.f22842i = max2;
            this.f22843j = i10;
            if (z5) {
                this.e = true;
            }
            if (this.f22839d && Build.VERSION.SDK_INT < 33 && (bitmap2 = this.f22836a) != null && !bitmap2.isRecycled() && (xVar = this.f22837b) != null && (this.e || !xVar.c())) {
                this.f22837b.e(this.f22836a);
                this.e = false;
            }
            ArrayList arrayList = this.f22840f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == null) {
                    it.remove();
                }
            }
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                LiquidGlassView liquidGlassView = (LiquidGlassView) ((WeakReference) obj).get();
                if (liquidGlassView != null) {
                    liquidGlassView.H();
                }
            }
        }
    }

    public final void g(LiquidGlassView liquidGlassView) {
        if (liquidGlassView != null) {
            Iterator it = this.f22840f.iterator();
            while (it.hasNext()) {
                LiquidGlassView liquidGlassView2 = (LiquidGlassView) ((WeakReference) it.next()).get();
                if (liquidGlassView2 == null || liquidGlassView2 == liquidGlassView) {
                    it.remove();
                }
            }
        }
    }
}
