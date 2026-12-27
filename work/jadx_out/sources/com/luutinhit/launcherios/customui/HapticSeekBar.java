package com.luutinhit.launcherios.customui;

import T3.f;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;

/* loaded from: classes.dex */
public class HapticSeekBar extends AppCompatSeekBar {

    /* renamed from: l, reason: collision with root package name */
    public SeekBar.OnSeekBarChangeListener f20254l;

    /* renamed from: m, reason: collision with root package name */
    public int f20255m;

    /* renamed from: n, reason: collision with root package name */
    public final f f20256n;

    public HapticSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        f fVar = new f(2, this);
        this.f20256n = fVar;
        setHapticFeedbackEnabled(true);
        this.f20255m = getProgress();
        super.setOnSeekBarChangeListener(fVar);
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.f20254l = onSeekBarChangeListener;
        super.setOnSeekBarChangeListener(this.f20256n);
    }
}
