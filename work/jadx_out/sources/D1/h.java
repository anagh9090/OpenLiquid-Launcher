package D1;

import A1.r;
import D.u;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.gms.internal.ads.C1110q;
import com.google.android.gms.internal.ads.C1394wd;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import y1.C2250b;

/* loaded from: classes.dex */
public final class h extends u {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f864l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f865m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i6, Object obj) {
        super(2);
        this.f864l = i6;
        this.f865m = obj;
    }

    private final void f() {
        boolean z5;
        try {
            z5 = C2250b.b((Context) this.f865m);
        } catch (T1.g | T1.h | IOException | IllegalStateException unused) {
            E1.k.f();
            z5 = false;
        }
        synchronized (E1.j.f1072b) {
            E1.j.f1073c = true;
            E1.j.f1074d = z5;
        }
        E1.k.h("Update ad debug logging enablement as " + z5);
    }

    @Override // D.u
    public final void d() {
        BitmapDrawable bitmapDrawable;
        switch (this.f864l) {
            case 0:
                I0.j jVar = r.f67A.f86u;
                b bVar = (b) this.f865m;
                Bitmap bitmap = (Bitmap) ((ConcurrentHashMap) jVar.f1536l).get(Integer.valueOf(bVar.f833m.f6947y.f39p));
                if (bitmap != null) {
                    A1.i iVar = bVar.f833m.f6947y;
                    boolean z5 = iVar.f37n;
                    Activity activity = bVar.f832l;
                    if (z5) {
                        float f6 = iVar.f38o;
                        if (f6 > 0.0f && f6 <= 25.0f) {
                            try {
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                                Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap);
                                RenderScript create = RenderScript.create(activity);
                                ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
                                Allocation createFromBitmap = Allocation.createFromBitmap(create, createScaledBitmap);
                                Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
                                create2.setRadius(f6);
                                create2.setInput(createFromBitmap);
                                create2.forEach(createFromBitmap2);
                                createFromBitmap2.copyTo(createBitmap);
                                bitmapDrawable = new BitmapDrawable(activity.getResources(), createBitmap);
                            } catch (RuntimeException unused) {
                                bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                            }
                            J.f6997l.post(new A1.d(5, this, bitmapDrawable));
                            return;
                        }
                    }
                    bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                    J.f6997l.post(new A1.d(5, this, bitmapDrawable));
                    return;
                }
                return;
            case 1:
                f();
                return;
            default:
                C1394wd c1394wd = (C1394wd) this.f865m;
                C0431ad c0431ad = new C0431ad(c1394wd.e, c1394wd.f15158f.f1050k);
                synchronized (((C1394wd) this.f865m).f15154a) {
                    try {
                        C1110q c1110q = r.f67A.f77l;
                        C1110q.n(((C1394wd) this.f865m).f15159h, c0431ad);
                    } catch (IllegalArgumentException unused2) {
                        E1.k.j(5);
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(2);
        this.f864l = 1;
        this.f865m = context;
    }
}
