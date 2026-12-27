package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Jh extends AbstractC0915lh {
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8 A[ADDED_TO_REGION, LOOP:6: B:42:0x00e8->B:43:0x00ea, LOOP_START, PHI: r0
      0x00e8: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:13:0x003d, B:43:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ByteBuffer byteBuffer) {
        int i6;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i7 = limit - position;
        int i8 = this.f12967b.f8740c;
        if (i8 != 3) {
            if (i8 != 4) {
                if (i8 != 21) {
                    if (i8 != 22) {
                        if (i8 != 268435456) {
                            if (i8 != 1342177280) {
                                if (i8 != 1610612736) {
                                    throw new IllegalStateException();
                                }
                            }
                        }
                        ByteBuffer i9 = i(i7);
                        i6 = this.f12967b.f8740c;
                        if (i6 != 3) {
                            if (i6 != 4) {
                                if (i6 != 21) {
                                    if (i6 != 22) {
                                        if (i6 != 268435456) {
                                            if (i6 != 1342177280) {
                                                if (i6 == 1610612736) {
                                                    while (position < limit) {
                                                        i9.put(byteBuffer.get(position + 1));
                                                        i9.put(byteBuffer.get(position));
                                                        position += 4;
                                                    }
                                                } else {
                                                    throw new IllegalStateException();
                                                }
                                            } else {
                                                while (position < limit) {
                                                    i9.put(byteBuffer.get(position + 1));
                                                    i9.put(byteBuffer.get(position));
                                                    position += 3;
                                                }
                                            }
                                        } else {
                                            while (position < limit) {
                                                i9.put(byteBuffer.get(position + 1));
                                                i9.put(byteBuffer.get(position));
                                                position += 2;
                                            }
                                        }
                                    } else {
                                        while (position < limit) {
                                            i9.put(byteBuffer.get(position + 2));
                                            i9.put(byteBuffer.get(position + 3));
                                            position += 4;
                                        }
                                    }
                                } else {
                                    while (position < limit) {
                                        i9.put(byteBuffer.get(position + 1));
                                        i9.put(byteBuffer.get(position + 2));
                                        position += 3;
                                    }
                                }
                            } else {
                                while (position < limit) {
                                    short max = (short) (Math.max(-1.0f, Math.min(byteBuffer.getFloat(position), 1.0f)) * 32767.0f);
                                    i9.put((byte) (max & 255));
                                    i9.put((byte) ((max >> 8) & 255));
                                    position += 4;
                                }
                            }
                        } else {
                            while (position < limit) {
                                i9.put((byte) 0);
                                i9.put((byte) ((byteBuffer.get(position) & 255) - 128));
                                position++;
                            }
                        }
                        byteBuffer.position(byteBuffer.limit());
                        i9.flip();
                    }
                }
                i7 /= 3;
            }
            i7 /= 2;
            ByteBuffer i92 = i(i7);
            i6 = this.f12967b.f8740c;
            if (i6 != 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            i92.flip();
        }
        i7 += i7;
        ByteBuffer i922 = i(i7);
        i6 = this.f12967b.f8740c;
        if (i6 != 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        i922.flip();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final Ig d(Ig ig) {
        int i6 = ig.f8740c;
        if (i6 != 3) {
            if (i6 != 2) {
                if (i6 != 268435456 && i6 != 21 && i6 != 1342177280 && i6 != 22 && i6 != 1610612736 && i6 != 4) {
                    throw new Vg(ig);
                }
            } else {
                return Ig.e;
            }
        }
        return new Ig(ig.f8738a, ig.f8739b, 2);
    }
}
