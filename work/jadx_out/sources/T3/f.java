package T3;

import android.widget.SeekBar;
import com.luutinhit.launcherios.customui.HapticSeekBar;

/* loaded from: classes.dex */
public final class f implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3306k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3307l;

    public /* synthetic */ f(int i6, Object obj) {
        this.f3306k = i6;
        this.f3307l = obj;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
        switch (this.f3306k) {
            case 0:
                if (z5) {
                    g gVar = (g) this.f3307l;
                    gVar.f3309d0.putInt("range", i6);
                    gVar.f3309d0.apply();
                    return;
                }
                return;
            case 1:
                if (z5) {
                    g gVar2 = (g) this.f3307l;
                    gVar2.f3309d0.putInt("delay", i6);
                    gVar2.f3309d0.apply();
                    return;
                }
                return;
            default:
                HapticSeekBar hapticSeekBar = (HapticSeekBar) this.f3307l;
                if (z5) {
                    if (i6 != hapticSeekBar.f20255m) {
                        hapticSeekBar.f20255m = i6;
                        hapticSeekBar.performHapticFeedback(4);
                    }
                } else {
                    hapticSeekBar.f20255m = i6;
                }
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = hapticSeekBar.f20254l;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(seekBar, i6, z5);
                    return;
                }
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.f3306k) {
            case 0:
            case 1:
                return;
            default:
                int progress = seekBar.getProgress();
                HapticSeekBar hapticSeekBar = (HapticSeekBar) this.f3307l;
                hapticSeekBar.f20255m = progress;
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = hapticSeekBar.f20254l;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStartTrackingTouch(seekBar);
                    return;
                }
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.f3306k) {
            case 0:
            case 1:
                return;
            default:
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = ((HapticSeekBar) this.f3307l).f20254l;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStopTrackingTouch(seekBar);
                    return;
                }
                return;
        }
    }

    private final void a(SeekBar seekBar) {
    }

    private final void b(SeekBar seekBar) {
    }

    private final void c(SeekBar seekBar) {
    }

    private final void d(SeekBar seekBar) {
    }
}
