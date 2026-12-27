package F3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.media.session.i;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.e;
import com.google.android.renderscript.R;
import r0.AbstractC2082q;
import r0.e0;

/* loaded from: classes.dex */
public final class a extends AbstractC2082q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1204d;
    public final b e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f1205f;
    public final Context g;

    public a(b bVar, Context context, int i6) {
        this.f1204d = i6;
        switch (i6) {
            case 1:
                this.f1205f = new Paint();
                this.e = bVar;
                this.g = context;
                return;
            default:
                this.f1205f = new Paint();
                this.e = bVar;
                this.g = context;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r0.AbstractC2082q
    public final void a(RecyclerView recyclerView, e0 e0Var) {
        switch (this.f1204d) {
            case 0:
                super.a(recyclerView, e0Var);
                ((c) e0Var).b(this.g);
                return;
            default:
                super.a(recyclerView, e0Var);
                ((c) e0Var).b(this.g);
                return;
        }
    }

    @Override // r0.AbstractC2082q
    public final long d(RecyclerView recyclerView, int i6) {
        switch (this.f1204d) {
            case 0:
                return i6 == 8 ? 200L : 350L;
            default:
                return i6 == 8 ? 200L : 350L;
        }
    }

    @Override // r0.AbstractC2082q
    public final float e() {
        switch (this.f1204d) {
            case 0:
                return 0.1f;
            default:
                return 0.1f;
        }
    }

    @Override // r0.AbstractC2082q
    public final int f(RecyclerView recyclerView, e0 e0Var) {
        switch (this.f1204d) {
            case 0:
                return AbstractC2082q.k(3, 32);
            default:
                return AbstractC2082q.k(3, 32);
        }
    }

    @Override // r0.AbstractC2082q
    public final float g() {
        switch (this.f1204d) {
            case 0:
                return 0.9f;
            default:
                return 0.9f;
        }
    }

    @Override // r0.AbstractC2082q
    public final boolean i() {
        switch (this.f1204d) {
            case 0:
                return true;
            default:
                return true;
        }
    }

    @Override // r0.AbstractC2082q
    public final boolean j() {
        switch (this.f1204d) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // r0.AbstractC2082q
    public final void l(Canvas canvas, RecyclerView recyclerView, e0 e0Var, float f6, float f7, int i6, boolean z5) {
        switch (this.f1204d) {
            case 0:
                super.l(canvas, recyclerView, e0Var, f6, f7, i6, z5);
                if (i6 == 1 && f6 > 0.0f) {
                    Context context = this.g;
                    Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_add_circle);
                    Paint paint = this.f1205f;
                    paint.setColor(i.l(context, R.color.green));
                    View view = e0Var.f23681k;
                    canvas.drawRect(view.getLeft() + e.E(0), view.getTop(), f6 + e.E(0), view.getBottom(), paint);
                    canvas.drawBitmap(decodeResource, view.getLeft() + e.E(20), (((view.getBottom() - view.getTop()) - decodeResource.getHeight()) / 2.0f) + view.getTop(), paint);
                    decodeResource.recycle();
                    return;
                }
                return;
            default:
                super.l(canvas, recyclerView, e0Var, f6, f7, i6, z5);
                if (i6 == 1 && f6 > 0.0f) {
                    Context context2 = this.g;
                    Bitmap decodeResource2 = BitmapFactory.decodeResource(context2.getResources(), R.drawable.ic_delete_image);
                    Paint paint2 = this.f1205f;
                    paint2.setColor(i.l(context2, R.color.red));
                    View view2 = e0Var.f23681k;
                    canvas.drawRect(view2.getLeft() + e.E(0), view2.getTop(), e.E(0) + f6, view2.getBottom(), paint2);
                    canvas.drawBitmap(decodeResource2, view2.getLeft() + e.E(20), (((view2.getBottom() - view2.getTop()) - decodeResource2.getHeight()) / 2.0f) + view2.getTop(), paint2);
                    decodeResource2.recycle();
                    return;
                }
                return;
        }
    }

    @Override // r0.AbstractC2082q
    public final void m(e0 e0Var) {
        switch (this.f1204d) {
            case 0:
                View view = e0Var.f23681k;
                return;
            default:
                View view2 = e0Var.f23681k;
                return;
        }
    }

    @Override // r0.AbstractC2082q
    public final boolean n(RecyclerView recyclerView, e0 e0Var, e0 e0Var2) {
        switch (this.f1204d) {
            case 0:
                if (e0Var.f23686p != e0Var2.f23686p) {
                    return false;
                }
                this.e.b(e0Var.h(), e0Var2.h());
                return true;
            default:
                if (e0Var.f23686p != e0Var2.f23686p) {
                    return false;
                }
                this.e.b(e0Var.h(), e0Var2.h());
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r0.AbstractC2082q
    public final void o(e0 e0Var, int i6) {
        switch (this.f1204d) {
            case 0:
                if (i6 != 0) {
                    ((c) e0Var).a(this.g);
                    return;
                }
                return;
            default:
                if (i6 != 0) {
                    ((c) e0Var).a(this.g);
                    return;
                }
                return;
        }
    }

    @Override // r0.AbstractC2082q
    public final void p(e0 e0Var, int i6) {
        switch (this.f1204d) {
            case 0:
                this.e.a(e0Var.h());
                return;
            default:
                this.e.a(e0Var.h());
                return;
        }
    }
}
