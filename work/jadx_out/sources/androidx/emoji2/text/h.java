package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m3.C1956d;
import r.C2040f;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: i, reason: collision with root package name */
    public static final Object f5958i = new Object();

    /* renamed from: j, reason: collision with root package name */
    public static volatile h f5959j;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f5960a;

    /* renamed from: b, reason: collision with root package name */
    public final C2040f f5961b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f5962c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f5963d;
    public final V1.i e;

    /* renamed from: f, reason: collision with root package name */
    public final g f5964f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final l f5965h;

    public h(o oVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f5960a = reentrantReadWriteLock;
        this.f5962c = 3;
        g gVar = (g) oVar.f5956b;
        this.f5964f = gVar;
        int i6 = oVar.f5955a;
        this.g = i6;
        this.f5965h = (l) oVar.f5957c;
        this.f5963d = new Handler(Looper.getMainLooper());
        this.f5961b = new C2040f(0);
        V1.i iVar = new V1.i(this);
        this.e = iVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i6 == 0) {
            try {
                this.f5962c = 0;
            } catch (Throwable th) {
                this.f5960a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                gVar.b(new d(iVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static h a() {
        h hVar;
        boolean z5;
        synchronized (f5958i) {
            try {
                hVar = f5959j;
                if (hVar != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return hVar;
    }

    public final int b() {
        this.f5960a.readLock().lock();
        try {
            return this.f5962c;
        } finally {
            this.f5960a.readLock().unlock();
        }
    }

    public final void c() {
        boolean z5;
        if (this.g == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (b() != 1) {
                this.f5960a.writeLock().lock();
                try {
                    if (this.f5962c == 0) {
                        return;
                    }
                    this.f5962c = 0;
                    this.f5960a.writeLock().unlock();
                    V1.i iVar = this.e;
                    h hVar = (h) iVar.f3706a;
                    try {
                        hVar.f5964f.b(new d(iVar));
                        return;
                    } catch (Throwable th) {
                        hVar.d(th);
                        return;
                    }
                } finally {
                    this.f5960a.writeLock().unlock();
                }
            }
            return;
        }
        throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f5960a.writeLock().lock();
        try {
            this.f5962c = 2;
            arrayList.addAll(this.f5961b);
            this.f5961b.clear();
            this.f5960a.writeLock().unlock();
            this.f5963d.post(new G0.n(arrayList, this.f5962c, th));
        } catch (Throwable th2) {
            this.f5960a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x016c, code lost:
    
        return r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:115:0x005c, B:118:0x0061, B:120:0x0065, B:122:0x0072, B:29:0x0080, B:31:0x0088, B:33:0x008b, B:35:0x008f, B:37:0x009b, B:39:0x009e, B:43:0x00ab, B:46:0x00b3, B:51:0x00d2, B:75:0x00de, B:79:0x00ec, B:80:0x00f1, B:63:0x0102, B:66:0x0109, B:54:0x010e, B:56:0x0119, B:85:0x0120, B:87:0x0124, B:89:0x012c, B:91:0x0130, B:94:0x0138, B:97:0x0146, B:98:0x014b, B:27:0x007b), top: B:114:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0144  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence e(CharSequence charSequence, int i6, int i7) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        m mVar;
        ?? r12;
        int codePointAt;
        int i8;
        int a6;
        s[] sVarArr;
        if (b() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (i6 >= 0) {
                if (i7 >= 0) {
                    if (i6 <= i7) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    com.bumptech.glide.d.g("start should be <= than end", z6);
                    Spannable spannable = null;
                    if (charSequence == null) {
                        return null;
                    }
                    if (i6 <= charSequence.length()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    com.bumptech.glide.d.g("start should be < than charSequence length", z7);
                    if (i7 <= charSequence.length()) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    com.bumptech.glide.d.g("end should be < than charSequence length", z8);
                    if (charSequence.length() != 0 && i6 != i7) {
                        m2.h hVar = (m2.h) this.e.f3707b;
                        hVar.getClass();
                        boolean z9 = charSequence instanceof r;
                        if (z9) {
                            ((r) charSequence).a();
                        }
                        if (!z9) {
                            try {
                                if (!(charSequence instanceof Spannable)) {
                                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i6 - 1, i7 + 1, s.class) <= i7) {
                                        spannable = new SpannableString(charSequence);
                                    }
                                    if (spannable != null && (sVarArr = (s[]) spannable.getSpans(i6, i7, s.class)) != null && sVarArr.length > 0) {
                                        for (s sVar : sVarArr) {
                                            int spanStart = spannable.getSpanStart(sVar);
                                            int spanEnd = spannable.getSpanEnd(sVar);
                                            if (spanStart != i7) {
                                                spannable.removeSpan(sVar);
                                            }
                                            i6 = Math.min(spanStart, i6);
                                            i7 = Math.max(spanEnd, i7);
                                        }
                                    }
                                    if (i6 != i7 && i6 < charSequence.length()) {
                                        mVar = new m((p) ((C1956d) hVar.f22687l).f22834n);
                                        r12 = spannable;
                                        codePointAt = Character.codePointAt(charSequence, i6);
                                        int i9 = 0;
                                        loop1: while (true) {
                                            i8 = i6;
                                            while (i6 < i7 && i9 < Integer.MAX_VALUE) {
                                                a6 = mVar.a(codePointAt);
                                                if (a6 == 1) {
                                                    if (a6 != 2) {
                                                        if (a6 == 3) {
                                                            if (!hVar.U(charSequence, i8, i6, ((p) mVar.f5980f).f5991b)) {
                                                                if (r12 == 0) {
                                                                    r12 = new SpannableString(charSequence);
                                                                }
                                                                r12.setSpan(new s(((p) mVar.f5980f).f5991b), i8, i6, 33);
                                                                i9++;
                                                            }
                                                        }
                                                    } else {
                                                        i6 += Character.charCount(codePointAt);
                                                        if (i6 < i7) {
                                                            codePointAt = Character.codePointAt(charSequence, i6);
                                                        }
                                                    }
                                                } else {
                                                    i8 += Character.charCount(Character.codePointAt(charSequence, i8));
                                                    if (i8 < i7) {
                                                        codePointAt = Character.codePointAt(charSequence, i8);
                                                    }
                                                    i6 = i8;
                                                }
                                            }
                                        }
                                        if (mVar.f5976a == 2 && ((p) mVar.e).f5991b != null && ((mVar.f5978c > 1 || mVar.d()) && i9 < Integer.MAX_VALUE)) {
                                            r12 = r12;
                                            if (!hVar.U(charSequence, i8, i6, ((p) mVar.e).f5991b)) {
                                                if (r12 == 0) {
                                                    r12 = new SpannableString(charSequence);
                                                }
                                                r12.setSpan(new s(((p) mVar.e).f5991b), i8, i6, 33);
                                            }
                                        }
                                        if (r12 == 0) {
                                            r12 = charSequence;
                                        }
                                        if (z9) {
                                            ((r) charSequence).b();
                                        }
                                        return r12;
                                    }
                                }
                            } finally {
                                if (z9) {
                                    ((r) charSequence).b();
                                }
                            }
                        }
                        spannable = (Spannable) charSequence;
                        if (spannable != null) {
                            while (r7 < r6) {
                            }
                        }
                        if (i6 != i7) {
                            mVar = new m((p) ((C1956d) hVar.f22687l).f22834n);
                            r12 = spannable;
                            codePointAt = Character.codePointAt(charSequence, i6);
                            int i92 = 0;
                            loop1: while (true) {
                                i8 = i6;
                                while (i6 < i7) {
                                    a6 = mVar.a(codePointAt);
                                    if (a6 == 1) {
                                    }
                                }
                            }
                            if (mVar.f5976a == 2) {
                                r12 = r12;
                                if (!hVar.U(charSequence, i8, i6, ((p) mVar.e).f5991b)) {
                                }
                            }
                            if (r12 == 0) {
                            }
                            if (z9) {
                            }
                            return r12;
                        }
                    }
                    return charSequence;
                }
                throw new IllegalArgumentException("end cannot be negative");
            }
            throw new IllegalArgumentException("start cannot be negative");
        }
        throw new IllegalStateException("Not initialized yet");
    }

    public final void f(f fVar) {
        com.bumptech.glide.d.j(fVar, "initCallback cannot be null");
        this.f5960a.writeLock().lock();
        try {
            if (this.f5962c != 1 && this.f5962c != 2) {
                this.f5961b.add(fVar);
                this.f5960a.writeLock().unlock();
            }
            this.f5963d.post(new G0.n(Arrays.asList(fVar), this.f5962c, (Throwable) null));
            this.f5960a.writeLock().unlock();
        } catch (Throwable th) {
            this.f5960a.writeLock().unlock();
            throw th;
        }
    }
}
