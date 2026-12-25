package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class DefaultToolErrorHandler implements ToolErrorHandler {
    private final Tool antlrTool;
    CharFormatter javaCharFormatter = new JavaCharFormatter();

    private void dumpSets(String[] strArr, int i, Grammar grammar, boolean z, int i2, Lookahead[] lookaheadArr) {
        StringBuffer stringBuffer = new StringBuffer(100);
        int i3 = 1;
        while (i3 <= i2) {
            stringBuffer.append("k==");
            stringBuffer.append(i3);
            stringBuffer.append(':');
            if (z) {
                String stringWithRanges = lookaheadArr[i3].fset.toStringWithRanges(",", this.javaCharFormatter);
                if (lookaheadArr[i3].containsEpsilon()) {
                    stringBuffer.append("<end-of-token>");
                    if (stringWithRanges.length() > 0) {
                        stringBuffer.append(',');
                    }
                }
                stringBuffer.append(stringWithRanges);
            } else {
                stringBuffer.append(lookaheadArr[i3].fset.toString(",", grammar.tokenManager.getVocabulary()));
            }
            strArr[i] = stringBuffer.toString();
            stringBuffer.setLength(0);
            i3++;
            i++;
        }
    }

    @Override // antlr.ToolErrorHandler
    public void warnAltAmbiguity(Grammar grammar, AlternativeBlock alternativeBlock, boolean z, int i, Lookahead[] lookaheadArr, int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer(100);
        if ((alternativeBlock instanceof RuleBlock) && ((RuleBlock) alternativeBlock).isLexerAutoGenRule()) {
            Alternative alternativeAt = alternativeBlock.getAlternativeAt(i2);
            Alternative alternativeAt2 = alternativeBlock.getAlternativeAt(i3);
            RuleRefElement ruleRefElement = (RuleRefElement) alternativeAt.head;
            RuleRefElement ruleRefElement2 = (RuleRefElement) alternativeAt2.head;
            String strReverseLexerRuleName = CodeGenerator.reverseLexerRuleName(ruleRefElement.targetRule);
            String strReverseLexerRuleName2 = CodeGenerator.reverseLexerRuleName(ruleRefElement2.targetRule);
            stringBuffer.append("lexical nondeterminism between rules ");
            stringBuffer.append(strReverseLexerRuleName);
            stringBuffer.append(" and ");
            stringBuffer.append(strReverseLexerRuleName2);
            stringBuffer.append(" upon");
        } else {
            if (z) {
                stringBuffer.append("lexical ");
            }
            stringBuffer.append("nondeterminism between alts ");
            stringBuffer.append(i2 + 1);
            stringBuffer.append(" and ");
            stringBuffer.append(i3 + 1);
            stringBuffer.append(" of block upon");
        }
        String[] strArr = new String[i + 1];
        strArr[0] = stringBuffer.toString();
        dumpSets(strArr, 1, grammar, z, i, lookaheadArr);
        this.antlrTool.warning(strArr, grammar.getFilename(), alternativeBlock.getLine(), alternativeBlock.getColumn());
    }

    @Override // antlr.ToolErrorHandler
    public void warnAltExitAmbiguity(Grammar grammar, BlockWithImpliedExitPath blockWithImpliedExitPath, boolean z, int i, Lookahead[] lookaheadArr, int i2) {
        String[] strArr = new String[i + 2];
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(z ? "lexical " : "");
        stringBuffer.append("nondeterminism upon");
        strArr[0] = stringBuffer.toString();
        dumpSets(strArr, 1, grammar, z, i, lookaheadArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("between alt ");
        stringBuffer2.append(i2 + 1);
        stringBuffer2.append(" and exit branch of block");
        strArr[i + 1] = stringBuffer2.toString();
        this.antlrTool.warning(strArr, grammar.getFilename(), blockWithImpliedExitPath.getLine(), blockWithImpliedExitPath.getColumn());
    }

    DefaultToolErrorHandler(Tool tool) {
        this.antlrTool = tool;
    }
}
