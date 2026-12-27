package B0;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: B0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0001b extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f217a = 1;

    /* renamed from: b, reason: collision with root package name */
    public Object f218b;

    public /* synthetic */ C0001b(Class cls, String str) {
        super(cls, str);
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f217a) {
            case 0:
                ((Drawable) obj).copyBounds((Rect) this.f218b);
                return new PointF(r0.left, r0.top);
            default:
                Matrix matrix = (Matrix) this.f218b;
                matrix.set(((ImageView) obj).getImageMatrix());
                return matrix;
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f217a) {
            case 0:
                Drawable drawable = (Drawable) obj;
                PointF pointF = (PointF) obj2;
                Rect rect = (Rect) this.f218b;
                drawable.copyBounds(rect);
                rect.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                drawable.setBounds(rect);
                return;
            default:
                ((ImageView) obj).setImageMatrix((Matrix) obj2);
                return;
        }
    }

    public C0001b() {
        super(Matrix.class, "imageMatrixProperty");
        this.f218b = new Matrix();
    }
}
