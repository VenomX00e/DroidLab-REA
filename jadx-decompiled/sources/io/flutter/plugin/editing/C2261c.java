package io.flutter.plugin.editing;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import p008B2.C0039g;
import p011C0.C0072s;
import p069O2.C1176m;
import p106Y2.C1496k;
import p110Z2.C1530i;

/* JADX INFO: renamed from: io.flutter.plugin.editing.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2261c extends BaseInputConnection implements InterfaceC2263e {

    /* JADX INFO: renamed from: a */
    public final C1176m f7743a;

    /* JADX INFO: renamed from: b */
    public final int f7744b;

    /* JADX INFO: renamed from: c */
    public final C0072s f7745c;

    /* JADX INFO: renamed from: d */
    public final C2264f f7746d;

    /* JADX INFO: renamed from: e */
    public final EditorInfo f7747e;

    /* JADX INFO: renamed from: f */
    public ExtractedTextRequest f7748f;

    /* JADX INFO: renamed from: g */
    public boolean f7749g;

    /* JADX INFO: renamed from: h */
    public CursorAnchorInfo.Builder f7750h;

    /* JADX INFO: renamed from: i */
    public final ExtractedText f7751i;

    /* JADX INFO: renamed from: j */
    public final InputMethodManager f7752j;

    /* JADX INFO: renamed from: k */
    public final DynamicLayout f7753k;

    /* JADX INFO: renamed from: l */
    public final C1496k f7754l;

    /* JADX INFO: renamed from: m */
    public final C0039g f7755m;

    /* JADX INFO: renamed from: n */
    public int f7756n;

    public C2261c(C1176m c1176m, int i4, C0072s c0072s, C0039g c0039g, C2264f c2264f, EditorInfo editorInfo) {
        FlutterJNI flutterJNI = new FlutterJNI();
        super(c1176m, true);
        this.f7749g = false;
        this.f7751i = new ExtractedText();
        this.f7756n = 0;
        this.f7743a = c1176m;
        this.f7744b = i4;
        this.f7745c = c0072s;
        this.f7746d = c2264f;
        c2264f.m4417a(this);
        this.f7747e = editorInfo;
        this.f7755m = c0039g;
        this.f7754l = new C1496k(24, flutterJNI);
        this.f7753k = new DynamicLayout(c2264f, new TextPaint(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f7752j = (InputMethodManager) c1176m.getContext().getSystemService("input_method");
    }

    @Override // io.flutter.plugin.editing.InterfaceC2263e
    /* JADX INFO: renamed from: a */
    public final void mo4412a(boolean z4) {
        C2264f c2264f = this.f7746d;
        c2264f.getClass();
        int selectionStart = Selection.getSelectionStart(c2264f);
        int selectionEnd = Selection.getSelectionEnd(c2264f);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(c2264f);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(c2264f);
        InputMethodManager inputMethodManager = this.f7752j;
        C1176m c1176m = this.f7743a;
        inputMethodManager.updateSelection(c1176m, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
        ExtractedTextRequest extractedTextRequest = this.f7748f;
        if (extractedTextRequest != null) {
            inputMethodManager.updateExtractedText(c1176m, extractedTextRequest.token, m4414c(extractedTextRequest));
        }
        if (this.f7749g) {
            inputMethodManager.updateCursorAnchorInfo(c1176m, m4413b());
        }
    }

    /* JADX INFO: renamed from: b */
    public final CursorAnchorInfo m4413b() {
        CursorAnchorInfo.Builder builder = this.f7750h;
        if (builder == null) {
            this.f7750h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        CursorAnchorInfo.Builder builder2 = this.f7750h;
        C2264f c2264f = this.f7746d;
        c2264f.getClass();
        int selectionStart = Selection.getSelectionStart(c2264f);
        c2264f.getClass();
        builder2.setSelectionRange(selectionStart, Selection.getSelectionEnd(c2264f));
        c2264f.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(c2264f);
        c2264f.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(c2264f);
        if (composingSpanStart < 0 || composingSpanEnd <= composingSpanStart) {
            this.f7750h.setComposingText(-1, "");
        } else {
            this.f7750h.setComposingText(composingSpanStart, c2264f.toString().subSequence(composingSpanStart, composingSpanEnd));
        }
        return this.f7750h.build();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f7746d.m4418b();
        this.f7756n++;
        return super.beginBatchEdit();
    }

    /* JADX INFO: renamed from: c */
    public final ExtractedText m4414c(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f7751i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        CharSequence string = this.f7746d;
        string.getClass();
        extractedText.selectionStart = Selection.getSelectionStart(string);
        string.getClass();
        extractedText.selectionEnd = Selection.getSelectionEnd(string);
        if (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) {
            string = string.toString();
        }
        extractedText.text = string;
        return extractedText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final void closeConnection() {
        super.closeConnection();
        this.f7746d.m4421e(this);
        while (this.f7756n > 0) {
            endBatchEdit();
            this.f7756n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i4, Bundle bundle) {
        int i5;
        if ((i4 & 1) != 0) {
            try {
                inputContentInfo.requestPermission();
                if (inputContentInfo.getDescription().getMimeTypeCount() > 0) {
                    inputContentInfo.requestPermission();
                    Uri contentUri = inputContentInfo.getContentUri();
                    String mimeType = inputContentInfo.getDescription().getMimeType(0);
                    Context context = this.f7743a.getContext();
                    if (contentUri != null) {
                        try {
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(contentUri);
                            if (inputStreamOpenInputStream != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    try {
                                        i5 = inputStreamOpenInputStream.read(bArr);
                                    } catch (IOException unused) {
                                        i5 = -1;
                                    }
                                    if (i5 == -1) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        HashMap map = new HashMap();
                                        map.put("mimeType", mimeType);
                                        map.put("data", byteArray);
                                        map.put("uri", contentUri.toString());
                                        ((C1530i) this.f7745c.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(this.f7744b), "TextInputAction.commitContent", map), null);
                                        inputContentInfo.releasePermission();
                                        return true;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i5);
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            inputContentInfo.releasePermission();
                            return false;
                        }
                    }
                    inputContentInfo.releasePermission();
                }
            } catch (Exception unused3) {
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x01ab A[ADDED_TO_REGION, EDGE_INSN: B:205:0x01ab->B:108:0x01ab BREAK  A[LOOP:4: B:143:0x022c->B:210:?], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131  */
    /* JADX WARN: Code duplicated, block: B:78:0x0138 A[EDGE_INSN: B:78:0x0138->B:18:0x0040 BREAK  A[LOOP:2: B:63:0x00fb->B:200:?]] */
    /* JADX WARN: Code duplicated, block: B:79:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:89:0x016f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0170 A[PHI: r11 r13
      0x0170: PHI (r11v5 int) = (r11v4 int), (r11v7 int) binds: [B:79:0x013f, B:89:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r13v16 int) = (r13v14 int), (r13v18 int) binds: [B:79:0x013f, B:89:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public final boolean m4415d(boolean z4, boolean z5) {
        int iCharCount;
        int iCharCount2;
        int iCharCount3;
        int iCharCount4;
        int iMin;
        int iCodePointBefore;
        int iCharCount5;
        int iCharCount6;
        boolean z6;
        int iCharCount7;
        int iCodePointBefore2;
        int iCharCount8;
        int iCharCount9;
        int iCodePointBefore3;
        int i4;
        int iCharCount10;
        C2264f c2264f = this.f7746d;
        int selectionStart = Selection.getSelectionStart(c2264f);
        int selectionEnd = Selection.getSelectionEnd(c2264f);
        int i5 = 0;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        C1496k c1496k = this.f7754l;
        if (z4) {
            FlutterJNI flutterJNI = (FlutterJNI) c1496k.f5212j;
            if (selectionEnd > 1 && (iCharCount6 = selectionEnd - (iCharCount5 = Character.charCount((iCodePointBefore = Character.codePointBefore(c2264f, selectionEnd))))) != 0) {
                if (iCodePointBefore == 10) {
                    if (Character.codePointBefore(c2264f, iCharCount6) == 13) {
                        iCharCount5++;
                    }
                } else if (flutterJNI.isCodePointRegionalIndicator(iCodePointBefore)) {
                    int iCodePointBefore4 = Character.codePointBefore(c2264f, iCharCount6);
                    int iCharCount11 = iCharCount6 - Character.charCount(iCodePointBefore4);
                    int i6 = 1;
                    while (iCharCount11 > 0 && flutterJNI.isCodePointRegionalIndicator(iCodePointBefore4)) {
                        iCodePointBefore4 = Character.codePointBefore(c2264f, iCharCount11);
                        iCharCount11 -= Character.charCount(iCodePointBefore4);
                        i6++;
                    }
                    if (i6 % 2 == 0) {
                        iCharCount5 += 2;
                    }
                } else if (iCodePointBefore == 8419) {
                    int iCodePointBefore5 = Character.codePointBefore(c2264f, iCharCount6);
                    int iCharCount12 = iCharCount6 - Character.charCount(iCodePointBefore5);
                    if (iCharCount12 > 0 && flutterJNI.isCodePointVariantSelector(iCodePointBefore5)) {
                        int iCodePointBefore6 = Character.codePointBefore(c2264f, iCharCount12);
                        if (C1496k.m2686x(iCodePointBefore6)) {
                            iCharCount10 = Character.charCount(iCodePointBefore6) + Character.charCount(iCodePointBefore5);
                            iCharCount5 += iCharCount10;
                        }
                    } else if (C1496k.m2686x(iCodePointBefore5)) {
                        iCharCount10 = Character.charCount(iCodePointBefore5);
                        iCharCount5 += iCharCount10;
                    }
                } else {
                    if (iCodePointBefore == 917631) {
                        int iCodePointBefore7 = Character.codePointBefore(c2264f, iCharCount6);
                        iCharCount6 -= Character.charCount(iCodePointBefore7);
                        iCodePointBefore = iCodePointBefore7;
                        while (iCharCount6 > 0 && 917536 <= iCodePointBefore && iCodePointBefore <= 917630) {
                            iCharCount5 += Character.charCount(iCodePointBefore);
                            iCodePointBefore = Character.codePointBefore(c2264f, iCharCount6);
                            iCharCount6 -= Character.charCount(iCodePointBefore);
                        }
                        if (flutterJNI.isCodePointEmoji(iCodePointBefore)) {
                            iCharCount5 += Character.charCount(iCodePointBefore);
                        } else {
                            i4 = selectionEnd - 2;
                        }
                    }
                    if (flutterJNI.isCodePointVariantSelector(iCodePointBefore)) {
                        iCodePointBefore = Character.codePointBefore(c2264f, iCharCount6);
                        if (flutterJNI.isCodePointEmoji(iCodePointBefore)) {
                            iCharCount5 += Character.charCount(iCodePointBefore);
                            iCharCount6 -= iCharCount5;
                            if (flutterJNI.isCodePointEmoji(iCodePointBefore)) {
                                z6 = false;
                                iCharCount7 = 0;
                                do {
                                    if (z6) {
                                        iCharCount5 = Character.charCount(iCodePointBefore) + iCharCount7 + 1 + iCharCount5;
                                        z6 = false;
                                    }
                                    if (!flutterJNI.isCodePointEmojiModifier(iCodePointBefore)) {
                                        if (iCharCount6 > 0) {
                                            iCodePointBefore3 = Character.codePointBefore(c2264f, iCharCount6);
                                            iCharCount6 -= Character.charCount(iCodePointBefore3);
                                            if (iCodePointBefore3 == 8205) {
                                                int iCodePointBefore8 = Character.codePointBefore(c2264f, iCharCount6);
                                                iCharCount6 -= Character.charCount(iCodePointBefore8);
                                                if (iCharCount6 > 0 || !flutterJNI.isCodePointVariantSelector(iCodePointBefore8)) {
                                                    iCharCount7 = 0;
                                                } else {
                                                    iCodePointBefore8 = Character.codePointBefore(c2264f, iCharCount6);
                                                    iCharCount7 = Character.charCount(iCodePointBefore8);
                                                    iCharCount6 -= Character.charCount(iCodePointBefore8);
                                                }
                                                iCodePointBefore = iCodePointBefore8;
                                                z6 = true;
                                            } else {
                                                iCodePointBefore = iCodePointBefore3;
                                                iCharCount7 = 0;
                                            }
                                        } else {
                                            iCharCount7 = 0;
                                        }
                                        if (iCharCount6 != 0 || !z6) {
                                            break;
                                        }
                                    } else {
                                        iCodePointBefore2 = Character.codePointBefore(c2264f, iCharCount6);
                                        iCharCount8 = iCharCount6 - Character.charCount(iCodePointBefore2);
                                        if (iCharCount8 > 0 && flutterJNI.isCodePointVariantSelector(iCodePointBefore2)) {
                                            iCodePointBefore2 = Character.codePointBefore(c2264f, iCharCount8);
                                            if (!flutterJNI.isCodePointEmoji(iCodePointBefore2)) {
                                                break;
                                            }
                                            iCharCount9 = Character.charCount(iCodePointBefore2);
                                            Character.charCount(iCodePointBefore2);
                                        } else {
                                            iCharCount9 = 0;
                                        }
                                        if (!flutterJNI.isCodePointEmojiModifierBase(iCodePointBefore2)) {
                                            break;
                                        }
                                        iCharCount5 += Character.charCount(iCodePointBefore2) + iCharCount9;
                                        break;
                                    }
                                } while (flutterJNI.isCodePointEmoji(iCodePointBefore));
                            }
                        }
                    } else if (flutterJNI.isCodePointEmoji(iCodePointBefore)) {
                        z6 = false;
                        iCharCount7 = 0;
                        do {
                            if (z6) {
                                iCharCount5 = Character.charCount(iCodePointBefore) + iCharCount7 + 1 + iCharCount5;
                                z6 = false;
                            }
                            if (!flutterJNI.isCodePointEmojiModifier(iCodePointBefore)) {
                                iCodePointBefore2 = Character.codePointBefore(c2264f, iCharCount6);
                                iCharCount8 = iCharCount6 - Character.charCount(iCodePointBefore2);
                                if (iCharCount8 > 0) {
                                    iCharCount9 = 0;
                                    if (!flutterJNI.isCodePointEmojiModifierBase(iCodePointBefore2)) {
                                        break;
                                    }
                                    iCharCount5 += Character.charCount(iCodePointBefore2) + iCharCount9;
                                    break;
                                }
                                iCharCount9 = 0;
                                if (!flutterJNI.isCodePointEmojiModifierBase(iCodePointBefore2)) {
                                    break;
                                }
                                iCharCount5 += Character.charCount(iCodePointBefore2) + iCharCount9;
                                break;
                            }
                            if (iCharCount6 > 0) {
                                iCodePointBefore3 = Character.codePointBefore(c2264f, iCharCount6);
                                iCharCount6 -= Character.charCount(iCodePointBefore3);
                                if (iCodePointBefore3 == 8205) {
                                    int iCodePointBefore9 = Character.codePointBefore(c2264f, iCharCount6);
                                    iCharCount6 -= Character.charCount(iCodePointBefore9);
                                    if (iCharCount6 > 0) {
                                        iCharCount7 = 0;
                                    } else {
                                        iCharCount7 = 0;
                                    }
                                    iCodePointBefore = iCodePointBefore9;
                                    z6 = true;
                                } else {
                                    iCodePointBefore = iCodePointBefore3;
                                    iCharCount7 = 0;
                                }
                            } else {
                                iCharCount7 = 0;
                            }
                            if (iCharCount6 != 0) {
                                break;
                            }
                        } while (flutterJNI.isCodePointEmoji(iCodePointBefore));
                    }
                }
                i4 = selectionEnd - iCharCount5;
            } else {
                i4 = 0;
            }
            iMin = Math.max(i4, 0);
        } else {
            FlutterJNI flutterJNI2 = (FlutterJNI) c1496k.f5212j;
            int length = c2264f.length();
            int i7 = length - 1;
            if (selectionEnd >= i7) {
                i5 = length;
            } else {
                int iCodePointAt = Character.codePointAt(c2264f, selectionEnd);
                int iCharCount13 = Character.charCount(iCodePointAt);
                int i8 = selectionEnd + iCharCount13;
                if (i8 != 0) {
                    if (iCodePointAt != 10) {
                        if (!flutterJNI2.isCodePointRegionalIndicator(iCodePointAt)) {
                            if (C1496k.m2686x(iCodePointAt)) {
                                iCharCount13 += Character.charCount(iCodePointAt);
                            }
                            if (iCodePointAt != 8419) {
                                if (flutterJNI2.isCodePointEmoji(iCodePointAt)) {
                                    boolean z7 = false;
                                    int i9 = 0;
                                    do {
                                        if (z7) {
                                            iCharCount13 = Character.charCount(iCodePointAt) + i9 + 1 + iCharCount13;
                                            z7 = false;
                                        }
                                        if (flutterJNI2.isCodePointEmojiModifier(iCodePointAt)) {
                                            break;
                                        }
                                        if (i8 < length) {
                                            int iCodePointAt2 = Character.codePointAt(c2264f, i8);
                                            int iCharCount14 = Character.charCount(iCodePointAt2) + i8;
                                            if (iCodePointAt2 != 8419) {
                                                if (flutterJNI2.isCodePointEmojiModifier(iCodePointAt2)) {
                                                    iCharCount4 = Character.charCount(iCodePointAt2);
                                                } else if (flutterJNI2.isCodePointVariantSelector(iCodePointAt2)) {
                                                    iCharCount4 = Character.charCount(iCodePointAt2);
                                                } else {
                                                    if (iCodePointAt2 == 8205) {
                                                        int iCodePointAt3 = Character.codePointAt(c2264f, iCharCount14);
                                                        int iCharCount15 = Character.charCount(iCodePointAt3) + iCharCount14;
                                                        if (iCharCount15 >= length || !flutterJNI2.isCodePointVariantSelector(iCodePointAt3)) {
                                                            iCodePointAt = iCodePointAt3;
                                                            i8 = iCharCount15;
                                                            z7 = true;
                                                        } else {
                                                            int iCodePointAt4 = Character.codePointAt(c2264f, iCharCount15);
                                                            int iCharCount16 = Character.charCount(iCodePointAt4);
                                                            int iCharCount17 = Character.charCount(iCodePointAt4) + iCharCount15;
                                                            i9 = iCharCount16;
                                                            i8 = iCharCount17;
                                                            iCodePointAt = iCodePointAt4;
                                                            z7 = true;
                                                        }
                                                        if (i8 < length || !z7) {
                                                            break;
                                                        }
                                                    } else {
                                                        iCodePointAt = iCodePointAt2;
                                                        i8 = iCharCount14;
                                                    }
                                                    i9 = 0;
                                                    if (i8 < length) {
                                                        break;
                                                    }
                                                }
                                                iCharCount13 += iCharCount4;
                                                break;
                                            }
                                            int iCodePointBefore10 = Character.codePointBefore(c2264f, iCharCount14);
                                            int iCharCount18 = Character.charCount(iCodePointBefore10) + iCharCount14;
                                            if (iCharCount18 < length && flutterJNI2.isCodePointVariantSelector(iCodePointBefore10)) {
                                                int iCodePointAt5 = Character.codePointAt(c2264f, iCharCount18);
                                                if (!C1496k.m2686x(iCodePointAt5)) {
                                                    break;
                                                }
                                                iCharCount2 = Character.charCount(iCodePointBefore10);
                                                iCharCount3 = Character.charCount(iCodePointAt5);
                                                iCharCount13 += iCharCount3 + iCharCount2;
                                                break;
                                            }
                                            if (!C1496k.m2686x(iCodePointBefore10)) {
                                                break;
                                            }
                                            iCharCount = Character.charCount(iCodePointBefore10);
                                            iCharCount13 += iCharCount;
                                            break;
                                        }
                                        i9 = 0;
                                        if (i8 < length) {
                                            break;
                                            break;
                                        }
                                    } while (flutterJNI2.isCodePointEmoji(iCodePointAt));
                                }
                            } else {
                                int iCodePointBefore11 = Character.codePointBefore(c2264f, i8);
                                int iCharCount19 = Character.charCount(iCodePointBefore11) + i8;
                                if (iCharCount19 < length && flutterJNI2.isCodePointVariantSelector(iCodePointBefore11)) {
                                    int iCodePointAt6 = Character.codePointAt(c2264f, iCharCount19);
                                    if (C1496k.m2686x(iCodePointAt6)) {
                                        iCharCount2 = Character.charCount(iCodePointBefore11);
                                        iCharCount3 = Character.charCount(iCodePointAt6);
                                        iCharCount13 += iCharCount3 + iCharCount2;
                                        break;
                                    }
                                } else if (C1496k.m2686x(iCodePointBefore11)) {
                                    iCharCount = Character.charCount(iCodePointBefore11);
                                    iCharCount13 += iCharCount;
                                    break;
                                }
                            }
                        } else if (i8 >= i7 || !flutterJNI2.isCodePointRegionalIndicator(Character.codePointAt(c2264f, i8))) {
                            i5 = i8;
                        } else {
                            int iCharCount20 = selectionEnd;
                            while (iCharCount20 > 0 && flutterJNI2.isCodePointRegionalIndicator(Character.codePointBefore(c2264f, selectionEnd))) {
                                iCharCount20 -= Character.charCount(Character.codePointBefore(c2264f, selectionEnd));
                                i5++;
                            }
                            if (i5 % 2 == 0) {
                                iCharCount13 += 2;
                            }
                        }
                    } else if (Character.codePointAt(c2264f, i8) == 13) {
                        iCharCount13++;
                    }
                    i5 = selectionEnd + iCharCount13;
                }
            }
            iMin = Math.min(i5, c2264f.length());
        }
        if (selectionStart != selectionEnd || z5) {
            setSelection(selectionStart, iMin);
            return true;
        }
        setSelection(iMin, iMin);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i5) {
        C2264f c2264f = this.f7746d;
        c2264f.getClass();
        if (Selection.getSelectionStart(c2264f) == -1) {
            return true;
        }
        return super.deleteSurroundingText(i4, i5);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4416e(boolean z4, boolean z5) {
        C2264f c2264f = this.f7746d;
        int selectionStart = Selection.getSelectionStart(c2264f);
        int selectionEnd = Selection.getSelectionEnd(c2264f);
        boolean z6 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z5) {
            z6 = true;
        }
        beginBatchEdit();
        DynamicLayout dynamicLayout = this.f7753k;
        if (z6) {
            if (z4) {
                Selection.moveUp(c2264f, dynamicLayout);
            } else {
                Selection.moveDown(c2264f, dynamicLayout);
            }
            int selectionStart2 = Selection.getSelectionStart(c2264f);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z4) {
                Selection.extendUp(c2264f, dynamicLayout);
            } else {
                Selection.extendDown(c2264f, dynamicLayout);
            }
            setSelection(Selection.getSelectionStart(c2264f), Selection.getSelectionEnd(c2264f));
        }
        endBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        boolean zEndBatchEdit = super.endBatchEdit();
        this.f7756n--;
        this.f7746d.m4419c();
        return zEndBatchEdit;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f7746d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i4) {
        this.f7748f = (i4 & 1) != 0 ? extractedTextRequest : null;
        return m4414c(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i4) {
        beginBatchEdit();
        boolean z4 = true;
        C2264f c2264f = this.f7746d;
        if (i4 == 16908319) {
            setSelection(0, c2264f.length());
        } else {
            C1176m c1176m = this.f7743a;
            if (i4 == 16908320) {
                int selectionStart = Selection.getSelectionStart(c2264f);
                int selectionEnd = Selection.getSelectionEnd(c2264f);
                if (selectionStart != selectionEnd) {
                    int iMin = Math.min(selectionStart, selectionEnd);
                    int iMax = Math.max(selectionStart, selectionEnd);
                    ((ClipboardManager) c1176m.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", c2264f.subSequence(iMin, iMax)));
                    c2264f.delete(iMin, iMax);
                    setSelection(iMin, iMin);
                }
            } else if (i4 == 16908321) {
                int selectionStart2 = Selection.getSelectionStart(c2264f);
                int selectionEnd2 = Selection.getSelectionEnd(c2264f);
                if (selectionStart2 != selectionEnd2) {
                    ((ClipboardManager) c1176m.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", c2264f.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
                }
            } else if (i4 == 16908322) {
                ClipData primaryClip = ((ClipboardManager) c1176m.getContext().getSystemService("clipboard")).getPrimaryClip();
                if (primaryClip != null) {
                    CharSequence charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(c1176m.getContext());
                    int iMax2 = Math.max(0, Selection.getSelectionStart(c2264f));
                    int iMax3 = Math.max(0, Selection.getSelectionEnd(c2264f));
                    int iMin2 = Math.min(iMax2, iMax3);
                    int iMax4 = Math.max(iMax2, iMax3);
                    if (iMin2 != iMax4) {
                        c2264f.delete(iMin2, iMax4);
                    }
                    c2264f.insert(iMin2, charSequenceCoerceToText);
                    int length = charSequenceCoerceToText.length() + iMin2;
                    setSelection(length, length);
                }
            } else {
                z4 = false;
            }
        }
        endBatchEdit();
        return z4;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i4) {
        int i5 = this.f7744b;
        C0072s c0072s = this.f7745c;
        if (i4 == 0) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.unspecified"), null);
            return true;
        }
        if (i4 == 1) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.newline"), null);
            return true;
        }
        if (i4 == 2) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.go"), null);
            return true;
        }
        if (i4 == 3) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.search"), null);
            return true;
        }
        if (i4 == 4) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.send"), null);
            return true;
        }
        if (i4 == 5) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.next"), null);
            return true;
        }
        if (i4 != 7) {
            ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.done"), null);
            return true;
        }
        ((C1530i) c0072s.f200j).m2770a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i5), "TextInputAction.previous"), null);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        C0072s c0072s = this.f7745c;
        c0072s.getClass();
        HashMap map = new HashMap();
        map.put("action", str);
        if (bundle != null) {
            HashMap map2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    map2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    map2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    map2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    map2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    map2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    map2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    map2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    map2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            map.put("data", map2);
        }
        ((C1530i) c0072s.f200j).m2770a("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(this.f7744b), map), null);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i4) {
        if ((i4 & 1) != 0) {
            this.f7752j.updateCursorAnchorInfo(this.f7743a, m4413b());
        }
        this.f7749g = (i4 & 2) != 0;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f7755m.m89G(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i4) {
        beginBatchEdit();
        boolean zCommitText = charSequence.length() == 0 ? super.commitText(charSequence, i4) : super.setComposingText(charSequence, i4);
        endBatchEdit();
        return zCommitText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setSelection(int i4, int i5) {
        beginBatchEdit();
        boolean selection = super.setSelection(i4, i5);
        endBatchEdit();
        return selection;
    }
}
