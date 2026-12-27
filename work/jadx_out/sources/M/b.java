package M;

import android.text.SpannableStringBuilder;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final String f2079b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f2080c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f2081d;
    public static final b e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2082a;

    static {
        f fVar = g.f2092c;
        f2079b = Character.toString((char) 8206);
        f2080c = Character.toString((char) 8207);
        f2081d = new b(false);
        e = new b(true);
    }

    public b(boolean z5) {
        f fVar = g.f2090a;
        this.f2082a = z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006e, code lost:
    
        if (r1 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0071, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0073, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0076, code lost:
    
        if (r0.f2077c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007c, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0080, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0083, code lost:
    
        if (r1 != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0086, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0089, code lost:
    
        if (r1 != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x008c, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f2077c = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int i9 = aVar.f2077c;
            if (i9 < aVar.f2076b && i6 == 0) {
                CharSequence charSequence2 = aVar.f2075a;
                char charAt = charSequence2.charAt(i9);
                aVar.f2078d = charAt;
                if (Character.isHighSurrogate(charAt)) {
                    int codePointAt = Character.codePointAt(charSequence2, aVar.f2077c);
                    aVar.f2077c = Character.charCount(codePointAt) + aVar.f2077c;
                    directionality = Character.getDirectionality(codePointAt);
                } else {
                    aVar.f2077c++;
                    char c6 = aVar.f2078d;
                    if (c6 < 1792) {
                        directionality = a.e[c6];
                    } else {
                        directionality = Character.getDirectionality(c6);
                    }
                }
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        if (directionality != 9) {
                            switch (directionality) {
                                case 14:
                                case 15:
                                    i8++;
                                    i7 = -1;
                                    continue;
                                case 16:
                                case 17:
                                    i8++;
                                    i7 = 1;
                                    continue;
                                case 18:
                                    i8--;
                                    i7 = 0;
                                    continue;
                            }
                        }
                    } else if (i8 == 0) {
                    }
                } else if (i8 == 0) {
                }
                i6 = i8;
            }
        }
        return -1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x0020. Please report as an issue. */
    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f2077c = aVar.f2076b;
        int i6 = 0;
        int i7 = 0;
        while (aVar.f2077c > 0) {
            byte a6 = aVar.a();
            if (a6 != 0) {
                if (a6 != 1 && a6 != 2) {
                    if (a6 != 9) {
                        switch (a6) {
                            case 14:
                            case 15:
                                if (i7 == i6) {
                                    return -1;
                                }
                                i6--;
                                break;
                            case 16:
                            case 17:
                                if (i7 == i6) {
                                    return 1;
                                }
                                i6--;
                                break;
                            case 18:
                                i6++;
                                break;
                            default:
                                if (i7 != 0) {
                                    break;
                                } else {
                                    i7 = i6;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i6 == 0) {
                        return 1;
                    }
                    if (i7 == 0) {
                        i7 = i6;
                    }
                }
            } else {
                if (i6 == 0) {
                    return -1;
                }
                if (i7 == 0) {
                    i7 = i6;
                }
            }
        }
        return 0;
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        f fVar;
        String str;
        f fVar2;
        char c6;
        f fVar3 = g.f2092c;
        if (charSequence == null) {
            return null;
        }
        boolean b2 = fVar3.b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (b2) {
            fVar = g.f2091b;
        } else {
            fVar = g.f2090a;
        }
        boolean b6 = fVar.b(charSequence, charSequence.length());
        String str2 = "";
        String str3 = f2080c;
        String str4 = f2079b;
        boolean z5 = this.f2082a;
        if (!z5 && (b6 || a(charSequence) == 1)) {
            str = str4;
        } else if (!z5 || (b6 && a(charSequence) != -1)) {
            str = "";
        } else {
            str = str3;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (b2 != z5) {
            if (b2) {
                c6 = 8235;
            } else {
                c6 = 8234;
            }
            spannableStringBuilder.append(c6);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (b2) {
            fVar2 = g.f2091b;
        } else {
            fVar2 = g.f2090a;
        }
        boolean b7 = fVar2.b(charSequence, charSequence.length());
        if (!z5 && (b7 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z5 && (!b7 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
