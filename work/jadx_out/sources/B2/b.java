package B2;

import I2.A;
import I2.z;
import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class b extends android.support.v4.media.session.i {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f466i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f467j;

    public /* synthetic */ b(int i6, Object obj) {
        this.f466i = i6;
        this.f467j = obj;
    }

    @Override // android.support.v4.media.session.i
    public final void x(int i6) {
        switch (this.f466i) {
            case 0:
                return;
            default:
                A a6 = (A) this.f467j;
                a6.f1546d = true;
                z zVar = (z) a6.e.get();
                if (zVar != null) {
                    zVar.a();
                    return;
                }
                return;
        }
    }

    @Override // android.support.v4.media.session.i
    public final void y(Typeface typeface, boolean z5) {
        CharSequence text;
        switch (this.f466i) {
            case 0:
                Chip chip = (Chip) this.f467j;
                f fVar = chip.f16143o;
                if (fVar.f491M0) {
                    text = fVar.f494O;
                } else {
                    text = chip.getText();
                }
                chip.setText(text);
                chip.requestLayout();
                chip.invalidate();
                return;
            default:
                if (!z5) {
                    A a6 = (A) this.f467j;
                    a6.f1546d = true;
                    z zVar = (z) a6.e.get();
                    if (zVar != null) {
                        zVar.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void p0(int i6) {
    }
}
