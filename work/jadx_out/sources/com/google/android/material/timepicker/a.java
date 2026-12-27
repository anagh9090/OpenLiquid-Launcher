package com.google.android.material.timepicker;

import I2.B;
import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class a extends B {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ChipTextInputComboView f16455k;

    public a(ChipTextInputComboView chipTextInputComboView) {
        this.f16455k = chipTextInputComboView;
    }

    @Override // I2.B, android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f16455k;
        Chip chip = chipTextInputComboView.f16427k;
        if (isEmpty) {
            chip.setText(String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt("00"))));
        } else {
            chip.setText(String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt(String.valueOf(editable)))));
        }
    }
}
