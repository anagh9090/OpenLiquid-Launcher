package B2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.google.android.renderscript.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d extends V.b {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ Chip f470A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Chip chip, Chip chip2) {
        super(chip2);
        this.f470A = chip;
    }

    @Override // V.b
    public final boolean A(int i6, int i7) {
        boolean z5 = false;
        if (i7 == 16) {
            Chip chip = this.f470A;
            if (i6 == 0) {
                return chip.performClick();
            }
            if (i6 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f16146r;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z5 = true;
                }
                if (chip.f16139D) {
                    chip.f16138C.G(1, 1);
                }
            }
        }
        return z5;
    }

    @Override // V.b
    public final void C(P.g gVar) {
        boolean z5;
        Chip chip = this.f470A;
        f fVar = chip.f16143o;
        if (fVar != null && fVar.f507a0) {
            z5 = true;
        } else {
            z5 = false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        accessibilityNodeInfo.setCheckable(z5);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        gVar.i(chip.getAccessibilityClassName());
        CharSequence text = chip.getText();
        if (Build.VERSION.SDK_INT >= 23) {
            gVar.m(text);
        } else {
            gVar.k(text);
        }
    }

    @Override // V.b
    public final void D(int i6, P.g gVar) {
        Rect closeIconTouchBoundsInt;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        CharSequence charSequence = "";
        if (i6 == 1) {
            Chip chip = this.f470A;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                gVar.k(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                gVar.k(context.getString(R.string.mtrl_chip_close_icon_content_description, charSequence).trim());
            }
            closeIconTouchBoundsInt = chip.getCloseIconTouchBoundsInt();
            accessibilityNodeInfo.setBoundsInParent(closeIconTouchBoundsInt);
            gVar.b(P.e.g);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
            return;
        }
        gVar.k("");
        accessibilityNodeInfo.setBoundsInParent(Chip.f16133H);
    }

    @Override // V.b
    public final void E(int i6, boolean z5) {
        if (i6 == 1) {
            Chip chip = this.f470A;
            chip.f16152x = z5;
            chip.refreshDrawableState();
        }
    }

    @Override // V.b
    public final int w(float f6, float f7) {
        RectF closeIconTouchBounds;
        Rect rect = Chip.f16133H;
        Chip chip = this.f470A;
        if (chip.d()) {
            closeIconTouchBounds = chip.getCloseIconTouchBounds();
            if (closeIconTouchBounds.contains(f6, f7)) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    @Override // V.b
    public final void x(ArrayList arrayList) {
        f fVar;
        arrayList.add(0);
        Rect rect = Chip.f16133H;
        Chip chip = this.f470A;
        if (chip.d() && (fVar = chip.f16143o) != null && fVar.f501U && chip.f16146r != null) {
            arrayList.add(1);
        }
    }
}
