package antlr;

import antlr.collections.impl.BitSet;
import java.io.PrintStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LLkAnalyzer implements LLkGrammarAnalyzer {
    private AlternativeBlock currentBlock;
    protected Tool tool;
    public boolean DEBUG_ANALYZER = false;
    protected Grammar grammar = null;
    protected boolean lexicalAnalysis = false;
    CharFormatter charFormatter = new JavaCharFormatter();

    public static boolean lookaheadEquivForApproxAndFullAnalysis(Lookahead[] lookaheadArr, int i) {
        for (int i2 = 1; i2 <= i - 1; i2++) {
            if (lookaheadArr[i2].fset.degree() > 1) {
                return false;
            }
        }
        return true;
    }

    private void removeCompetingPredictionSetsFromWildcard(Lookahead[] lookaheadArr, AlternativeElement alternativeElement, int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            int i3 = 0;
            while (true) {
                AlternativeBlock alternativeBlock = this.currentBlock;
                if (i3 < alternativeBlock.analysisAlt) {
                    lookaheadArr[i2].fset.subtractInPlace(alternativeBlock.getAlternativeAt(i3).head.look(i2).fset);
                    i3++;
                }
            }
        }
    }

    private void reset() {
        this.grammar = null;
        this.DEBUG_ANALYZER = false;
        this.currentBlock = null;
        this.lexicalAnalysis = false;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public boolean deterministic(AlternativeBlock alternativeBlock) {
        boolean z;
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("deterministic(");
            stringBuffer.append(alternativeBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        int size = alternativeBlock.alternatives.size();
        AlternativeBlock alternativeBlock2 = this.currentBlock;
        this.currentBlock = alternativeBlock;
        if (!alternativeBlock.greedy && !(alternativeBlock instanceof OneOrMoreBlock) && !(alternativeBlock instanceof ZeroOrMoreBlock)) {
            this.tool.warning("Being nongreedy only makes sense for (...)+ and (...)*", this.grammar.getFilename(), alternativeBlock.getLine(), alternativeBlock.getColumn());
        }
        int i = 1;
        if (size == 1) {
            AlternativeElement alternativeElement = alternativeBlock.getAlternativeAt(0).head;
            this.currentBlock.alti = 0;
            alternativeBlock.getAlternativeAt(0).cache[1] = alternativeElement.look(1);
            alternativeBlock.getAlternativeAt(0).lookaheadDepth = 1;
            this.currentBlock = alternativeBlock2;
            return true;
        }
        boolean z2 = true;
        int i2 = 0;
        while (i2 < size - 1) {
            AlternativeBlock alternativeBlock3 = this.currentBlock;
            alternativeBlock3.alti = i2;
            alternativeBlock3.analysisAlt = i2;
            int i3 = i2 + 1;
            alternativeBlock3.altj = i3;
            int i4 = i3;
            while (i4 < size) {
                this.currentBlock.altj = i4;
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("comparing ");
                    stringBuffer2.append(i2);
                    stringBuffer2.append(" against alt ");
                    stringBuffer2.append(i4);
                    printStream2.println(stringBuffer2.toString());
                }
                this.currentBlock.analysisAlt = i4;
                Lookahead[] lookaheadArr = new Lookahead[this.grammar.maxk + i];
                int i5 = 1;
                while (true) {
                    if (this.DEBUG_ANALYZER) {
                        PrintStream printStream3 = System.out;
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("checking depth ");
                        stringBuffer3.append(i5);
                        stringBuffer3.append("<=");
                        stringBuffer3.append(this.grammar.maxk);
                        printStream3.println(stringBuffer3.toString());
                    }
                    Lookahead altLookahead = getAltLookahead(alternativeBlock, i2, i5);
                    Lookahead altLookahead2 = getAltLookahead(alternativeBlock, i4, i5);
                    if (this.DEBUG_ANALYZER) {
                        PrintStream printStream4 = System.out;
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("p is ");
                        stringBuffer4.append(altLookahead.toString(",", this.charFormatter, this.grammar));
                        printStream4.println(stringBuffer4.toString());
                    }
                    if (this.DEBUG_ANALYZER) {
                        PrintStream printStream5 = System.out;
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append("q is ");
                        stringBuffer5.append(altLookahead2.toString(",", this.charFormatter, this.grammar));
                        printStream5.println(stringBuffer5.toString());
                    }
                    lookaheadArr[i5] = altLookahead.intersection(altLookahead2);
                    if (this.DEBUG_ANALYZER) {
                        PrintStream printStream6 = System.out;
                        StringBuffer stringBuffer6 = new StringBuffer();
                        stringBuffer6.append("intersection at depth ");
                        stringBuffer6.append(i5);
                        stringBuffer6.append(" is ");
                        stringBuffer6.append(lookaheadArr[i5].toString());
                        printStream6.println(stringBuffer6.toString());
                    }
                    if (lookaheadArr[i5].nil()) {
                        z = false;
                    } else {
                        i5++;
                        z = true;
                    }
                    if (!z || i5 > this.grammar.maxk) {
                        break;
                    }
                    z2 = z2;
                }
                Alternative alternativeAt = alternativeBlock.getAlternativeAt(i2);
                Alternative alternativeAt2 = alternativeBlock.getAlternativeAt(i4);
                if (z) {
                    alternativeAt.lookaheadDepth = GrammarAnalyzer.NONDETERMINISTIC;
                    alternativeAt2.lookaheadDepth = GrammarAnalyzer.NONDETERMINISTIC;
                    if (alternativeAt.synPred != null) {
                        if (this.DEBUG_ANALYZER) {
                            PrintStream printStream7 = System.out;
                            StringBuffer stringBuffer7 = new StringBuffer();
                            stringBuffer7.append("alt ");
                            stringBuffer7.append(i2);
                            stringBuffer7.append(" has a syn pred");
                            printStream7.println(stringBuffer7.toString());
                        }
                    } else if (alternativeAt.semPred == null) {
                        if (!altUsesWildcardDefault(alternativeAt2) && ((alternativeBlock.warnWhenFollowAmbig || (!(alternativeAt.head instanceof BlockEndElement) && !(alternativeAt2.head instanceof BlockEndElement))) && alternativeBlock.generateAmbigWarnings)) {
                            if (alternativeBlock.greedySet && alternativeBlock.greedy) {
                                AlternativeElement alternativeElement2 = alternativeAt.head;
                                if ((!(alternativeElement2 instanceof BlockEndElement) || (alternativeAt2.head instanceof BlockEndElement)) && (!(alternativeAt2.head instanceof BlockEndElement) || (alternativeElement2 instanceof BlockEndElement))) {
                                }
                            }
                            ToolErrorHandler toolErrorHandler = this.tool.errorHandler;
                            Grammar grammar = this.grammar;
                            toolErrorHandler.warnAltAmbiguity(grammar, alternativeBlock, this.lexicalAnalysis, grammar.maxk, lookaheadArr, i2, i4);
                        }
                        z2 = false;
                    } else if (this.DEBUG_ANALYZER) {
                        PrintStream printStream8 = System.out;
                        StringBuffer stringBuffer8 = new StringBuffer();
                        stringBuffer8.append("alt ");
                        stringBuffer8.append(i2);
                        stringBuffer8.append(" has a sem pred");
                        printStream8.println(stringBuffer8.toString());
                    }
                    z2 = false;
                } else {
                    i4 = i4;
                    alternativeAt.lookaheadDepth = Math.max(alternativeAt.lookaheadDepth, i5);
                    alternativeAt2.lookaheadDepth = Math.max(alternativeAt2.lookaheadDepth, i5);
                    z2 = z2;
                }
                i4++;
                i = 1;
            }
            i2 = i3;
        }
        this.currentBlock = alternativeBlock2;
        return z2;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, ActionElement actionElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookAction(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(actionElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        return actionElement.next.look(i);
    }

    private void removeCompetingPredictionSets(BitSet bitSet, AlternativeElement alternativeElement) {
        AlternativeBlock alternativeBlock = this.currentBlock;
        AlternativeElement alternativeElement2 = alternativeBlock.getAlternativeAt(alternativeBlock.analysisAlt).head;
        if (alternativeElement2 instanceof TreeElement) {
            if (((TreeElement) alternativeElement2).root != alternativeElement) {
                return;
            }
        } else if (alternativeElement != alternativeElement2) {
            return;
        }
        int i = 0;
        while (true) {
            AlternativeBlock alternativeBlock2 = this.currentBlock;
            if (i >= alternativeBlock2.analysisAlt) {
                return;
            }
            bitSet.subtractInPlace(alternativeBlock2.getAlternativeAt(i).head.look(1).fset);
            i++;
        }
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead FOLLOW(int i, RuleEndElement ruleEndElement) {
        Object obj;
        RuleBlock ruleBlock = (RuleBlock) ruleEndElement.block;
        String strEncodeLexerRuleName = this.lexicalAnalysis ? CodeGenerator.encodeLexerRuleName(ruleBlock.getRuleName()) : ruleBlock.getRuleName();
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("FOLLOW(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(strEncodeLexerRuleName);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        boolean[] zArr = ruleEndElement.lock;
        if (zArr[i]) {
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("FOLLOW cycle to ");
                stringBuffer2.append(strEncodeLexerRuleName);
                printStream2.println(stringBuffer2.toString());
            }
            return new Lookahead(strEncodeLexerRuleName);
        }
        if (ruleEndElement.cache[i] != null) {
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("cache entry FOLLOW(");
                stringBuffer3.append(i);
                stringBuffer3.append(") for ");
                stringBuffer3.append(strEncodeLexerRuleName);
                stringBuffer3.append(": ");
                stringBuffer3.append(ruleEndElement.cache[i].toString(",", this.charFormatter, this.grammar));
                printStream3.println(stringBuffer3.toString());
            }
            Lookahead lookahead = ruleEndElement.cache[i];
            String str = lookahead.cycle;
            if (str == null) {
                return (Lookahead) lookahead.clone();
            }
            RuleEndElement ruleEndElement2 = ((RuleSymbol) this.grammar.getSymbol(str)).getBlock().endNode;
            if (ruleEndElement2.cache[i] == null) {
                return (Lookahead) ruleEndElement.cache[i].clone();
            }
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream4 = System.out;
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("combining FOLLOW(");
                stringBuffer4.append(i);
                stringBuffer4.append(") for ");
                stringBuffer4.append(strEncodeLexerRuleName);
                stringBuffer4.append(": from ");
                stringBuffer4.append(ruleEndElement.cache[i].toString(",", this.charFormatter, this.grammar));
                stringBuffer4.append(" with FOLLOW for ");
                stringBuffer4.append(((RuleBlock) ruleEndElement2.block).getRuleName());
                stringBuffer4.append(": ");
                stringBuffer4.append(ruleEndElement2.cache[i].toString(",", this.charFormatter, this.grammar));
                printStream4.println(stringBuffer4.toString());
            }
            Lookahead lookahead2 = ruleEndElement2.cache[i];
            if (lookahead2.cycle == null) {
                ruleEndElement.cache[i].combineWith(lookahead2);
                ruleEndElement.cache[i].cycle = null;
            } else {
                Lookahead lookaheadFOLLOW = FOLLOW(i, ruleEndElement2);
                ruleEndElement.cache[i].combineWith(lookaheadFOLLOW);
                ruleEndElement.cache[i].cycle = lookaheadFOLLOW.cycle;
            }
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream5 = System.out;
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("saving FOLLOW(");
                stringBuffer5.append(i);
                stringBuffer5.append(") for ");
                stringBuffer5.append(strEncodeLexerRuleName);
                stringBuffer5.append(": from ");
                stringBuffer5.append(ruleEndElement.cache[i].toString(",", this.charFormatter, this.grammar));
                printStream5.println(stringBuffer5.toString());
            }
            return (Lookahead) ruleEndElement.cache[i].clone();
        }
        zArr[i] = true;
        Lookahead lookahead3 = new Lookahead();
        RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.getSymbol(strEncodeLexerRuleName);
        for (int i2 = 0; i2 < ruleSymbol.numReferences(); i2++) {
            RuleRefElement reference = ruleSymbol.getReference(i2);
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream6 = System.out;
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("next[");
                stringBuffer6.append(strEncodeLexerRuleName);
                stringBuffer6.append("] is ");
                stringBuffer6.append(reference.next.toString());
                printStream6.println(stringBuffer6.toString());
            }
            Lookahead lookaheadLook = reference.next.look(i);
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream7 = System.out;
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("FIRST of next[");
                stringBuffer7.append(strEncodeLexerRuleName);
                stringBuffer7.append("] ptr is ");
                stringBuffer7.append(lookaheadLook.toString());
                printStream7.println(stringBuffer7.toString());
            }
            String str2 = lookaheadLook.cycle;
            if (str2 == null || !str2.equals(strEncodeLexerRuleName)) {
                obj = null;
            } else {
                obj = null;
                lookaheadLook.cycle = null;
            }
            lookahead3.combineWith(lookaheadLook);
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream8 = System.out;
                StringBuffer stringBuffer8 = new StringBuffer();
                stringBuffer8.append("combined FOLLOW[");
                stringBuffer8.append(strEncodeLexerRuleName);
                stringBuffer8.append("] is ");
                stringBuffer8.append(lookahead3.toString());
                printStream8.println(stringBuffer8.toString());
            }
        }
        ruleEndElement.lock[i] = false;
        if (lookahead3.fset.nil() && lookahead3.cycle == null) {
            Grammar grammar = this.grammar;
            if (grammar instanceof TreeWalkerGrammar) {
                lookahead3.fset.add(3);
            } else if (grammar instanceof LexerGrammar) {
                lookahead3.setEpsilon();
            } else {
                lookahead3.fset.add(1);
            }
        }
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream9 = System.out;
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append("saving FOLLOW(");
            stringBuffer9.append(i);
            stringBuffer9.append(") for ");
            stringBuffer9.append(strEncodeLexerRuleName);
            stringBuffer9.append(": ");
            stringBuffer9.append(lookahead3.toString(",", this.charFormatter, this.grammar));
            printStream9.println(stringBuffer9.toString());
        }
        ruleEndElement.cache[i] = (Lookahead) lookahead3.clone();
        return lookahead3;
    }

    protected boolean altUsesWildcardDefault(Alternative alternative) {
        AlternativeElement alternativeElement = alternative.head;
        if ((alternativeElement instanceof TreeElement) && (((TreeElement) alternativeElement).root instanceof WildcardElement)) {
            return true;
        }
        return (alternativeElement instanceof WildcardElement) && (alternativeElement.next instanceof BlockEndElement);
    }

    public boolean deterministicImpliedPath(BlockWithImpliedExitPath blockWithImpliedExitPath) {
        boolean z;
        int size = blockWithImpliedExitPath.getAlternatives().size();
        this.currentBlock.altj = -1;
        if (this.DEBUG_ANALYZER) {
            System.out.println("deterministicImpliedPath");
        }
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            Alternative alternativeAt = blockWithImpliedExitPath.getAlternativeAt(i);
            if (alternativeAt.head instanceof BlockEndElement) {
                this.tool.warning("empty alternative makes no sense in (...)* or (...)+", this.grammar.getFilename(), blockWithImpliedExitPath.getLine(), blockWithImpliedExitPath.getColumn());
            }
            Lookahead[] lookaheadArr = new Lookahead[this.grammar.maxk + 1];
            int i2 = 1;
            do {
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream = System.out;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("checking depth ");
                    stringBuffer.append(i2);
                    stringBuffer.append("<=");
                    stringBuffer.append(this.grammar.maxk);
                    printStream.println(stringBuffer.toString());
                }
                Lookahead lookaheadLook = blockWithImpliedExitPath.next.look(i2);
                blockWithImpliedExitPath.exitCache[i2] = lookaheadLook;
                this.currentBlock.alti = i;
                Lookahead altLookahead = getAltLookahead(blockWithImpliedExitPath, i, i2);
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("follow is ");
                    stringBuffer2.append(lookaheadLook.toString(",", this.charFormatter, this.grammar));
                    printStream2.println(stringBuffer2.toString());
                }
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("p is ");
                    stringBuffer3.append(altLookahead.toString(",", this.charFormatter, this.grammar));
                    printStream3.println(stringBuffer3.toString());
                }
                lookaheadArr[i2] = lookaheadLook.intersection(altLookahead);
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream4 = System.out;
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("intersection at depth ");
                    stringBuffer4.append(i2);
                    stringBuffer4.append(" is ");
                    stringBuffer4.append(lookaheadArr[i2]);
                    printStream4.println(stringBuffer4.toString());
                }
                if (lookaheadArr[i2].nil()) {
                    z = false;
                } else {
                    i2++;
                    z = true;
                }
                if (!z) {
                    break;
                }
            } while (i2 <= this.grammar.maxk);
            if (z) {
                alternativeAt.lookaheadDepth = GrammarAnalyzer.NONDETERMINISTIC;
                blockWithImpliedExitPath.exitLookaheadDepth = GrammarAnalyzer.NONDETERMINISTIC;
                Alternative alternativeAt2 = blockWithImpliedExitPath.getAlternativeAt(this.currentBlock.alti);
                if (blockWithImpliedExitPath.warnWhenFollowAmbig && blockWithImpliedExitPath.generateAmbigWarnings) {
                    boolean z4 = blockWithImpliedExitPath.greedy;
                    if (z4 && blockWithImpliedExitPath.greedySet && !(alternativeAt2.head instanceof BlockEndElement)) {
                        if (this.DEBUG_ANALYZER) {
                            System.out.println("greedy loop");
                        }
                    } else if (z4 || (alternativeAt2.head instanceof BlockEndElement)) {
                        ToolErrorHandler toolErrorHandler = this.tool.errorHandler;
                        Grammar grammar = this.grammar;
                        toolErrorHandler.warnAltExitAmbiguity(grammar, blockWithImpliedExitPath, this.lexicalAnalysis, grammar.maxk, lookaheadArr, i);
                    } else {
                        if (this.DEBUG_ANALYZER) {
                            System.out.println("nongreedy loop");
                        }
                        if (!lookaheadEquivForApproxAndFullAnalysis(blockWithImpliedExitPath.exitCache, this.grammar.maxk)) {
                            this.tool.warning(new String[]{"nongreedy block may exit incorrectly due", "\tto limitations of linear approximate lookahead (first k-1 sets", "\tin lookahead not singleton)."}, this.grammar.getFilename(), blockWithImpliedExitPath.getLine(), blockWithImpliedExitPath.getColumn());
                        }
                    }
                }
                z2 = false;
            } else {
                alternativeAt.lookaheadDepth = Math.max(alternativeAt.lookaheadDepth, i2);
                blockWithImpliedExitPath.exitLookaheadDepth = Math.max(blockWithImpliedExitPath.exitLookaheadDepth, i2);
            }
        }
        return z2;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public void setGrammar(Grammar grammar) {
        if (this.grammar != null) {
            reset();
        }
        this.grammar = grammar;
        this.lexicalAnalysis = grammar instanceof LexerGrammar;
        this.DEBUG_ANALYZER = grammar.analyzerDebug;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public boolean subruleCanBeInverted(AlternativeBlock alternativeBlock, boolean z) {
        if ((alternativeBlock instanceof ZeroOrMoreBlock) || (alternativeBlock instanceof OneOrMoreBlock) || (alternativeBlock instanceof SynPredBlock) || alternativeBlock.alternatives.size() == 0) {
            return false;
        }
        for (int i = 0; i < alternativeBlock.alternatives.size(); i++) {
            Alternative alternativeAt = alternativeBlock.getAlternativeAt(i);
            if (alternativeAt.synPred == null && alternativeAt.semPred == null && alternativeAt.exceptionSpec == null) {
                AlternativeElement alternativeElement = alternativeAt.head;
                if (((alternativeElement instanceof CharLiteralElement) || (alternativeElement instanceof TokenRefElement) || (alternativeElement instanceof CharRangeElement) || (alternativeElement instanceof TokenRangeElement) || ((alternativeElement instanceof StringLiteralElement) && !z)) && (alternativeElement.next instanceof BlockEndElement) && alternativeElement.getAutoGenType() == 1) {
                    continue;
                }
            }
            return false;
        }
        return true;
    }

    public LLkAnalyzer(Tool tool) {
        this.tool = null;
        this.tool = tool;
    }

    private Lookahead getAltLookahead(AlternativeBlock alternativeBlock, int i, int i2) {
        Alternative alternativeAt = alternativeBlock.getAlternativeAt(i);
        AlternativeElement alternativeElement = alternativeAt.head;
        Lookahead lookahead = alternativeAt.cache[i2];
        if (lookahead == null) {
            Lookahead lookaheadLook = alternativeElement.look(i2);
            alternativeAt.cache[i2] = lookaheadLook;
            return lookaheadLook;
        }
        return lookahead;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, AlternativeBlock alternativeBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookAltBlk(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(alternativeBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        AlternativeBlock alternativeBlock2 = this.currentBlock;
        this.currentBlock = alternativeBlock;
        Lookahead lookahead = new Lookahead();
        for (int i2 = 0; i2 < alternativeBlock.alternatives.size(); i2++) {
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("alt ");
                stringBuffer2.append(i2);
                stringBuffer2.append(" of ");
                stringBuffer2.append(alternativeBlock);
                printStream2.println(stringBuffer2.toString());
            }
            this.currentBlock.analysisAlt = i2;
            Alternative alternativeAt = alternativeBlock.getAlternativeAt(i2);
            AlternativeElement alternativeElement = alternativeAt.head;
            if (this.DEBUG_ANALYZER && alternativeElement == alternativeAt.tail) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("alt ");
                stringBuffer3.append(i2);
                stringBuffer3.append(" is empty");
                printStream3.println(stringBuffer3.toString());
            }
            lookahead.combineWith(alternativeElement.look(i));
        }
        if (i == 1 && alternativeBlock.not && subruleCanBeInverted(alternativeBlock, this.lexicalAnalysis)) {
            if (this.lexicalAnalysis) {
                BitSet bitSet = (BitSet) ((LexerGrammar) this.grammar).charVocabulary.clone();
                for (int i3 : lookahead.fset.toArray()) {
                    bitSet.remove(i3);
                }
                lookahead.fset = bitSet;
            } else {
                lookahead.fset.notInPlace(4, this.grammar.tokenManager.maxTokenType());
            }
        }
        this.currentBlock = alternativeBlock2;
        return lookahead;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, BlockEndElement blockEndElement) {
        Lookahead lookaheadLook;
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookBlockEnd(");
            stringBuffer.append(i);
            stringBuffer.append(", ");
            stringBuffer.append(blockEndElement.block);
            stringBuffer.append("); lock is ");
            stringBuffer.append(blockEndElement.lock[i]);
            printStream.println(stringBuffer.toString());
        }
        boolean[] zArr = blockEndElement.lock;
        if (zArr[i]) {
            return new Lookahead();
        }
        AlternativeBlock alternativeBlock = blockEndElement.block;
        if (!(alternativeBlock instanceof ZeroOrMoreBlock) && !(alternativeBlock instanceof OneOrMoreBlock)) {
            lookaheadLook = new Lookahead();
        } else {
            zArr[i] = true;
            lookaheadLook = look(i, alternativeBlock);
            blockEndElement.lock[i] = false;
        }
        AlternativeBlock alternativeBlock2 = blockEndElement.block;
        if (alternativeBlock2 instanceof TreeElement) {
            lookaheadLook.combineWith(Lookahead.of(3));
        } else if (alternativeBlock2 instanceof SynPredBlock) {
            lookaheadLook.setEpsilon();
        } else {
            lookaheadLook.combineWith(alternativeBlock2.next.look(i));
        }
        return lookaheadLook;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, CharLiteralElement charLiteralElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookCharLiteral(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(charLiteralElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (i > 1) {
            return charLiteralElement.next.look(i - 1);
        }
        if (this.lexicalAnalysis) {
            if (charLiteralElement.not) {
                BitSet bitSet = (BitSet) ((LexerGrammar) this.grammar).charVocabulary.clone();
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("charVocab is ");
                    stringBuffer2.append(bitSet.toString());
                    printStream2.println(stringBuffer2.toString());
                }
                removeCompetingPredictionSets(bitSet, charLiteralElement);
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("charVocab after removal of prior alt lookahead ");
                    stringBuffer3.append(bitSet.toString());
                    printStream3.println(stringBuffer3.toString());
                }
                bitSet.clear(charLiteralElement.getType());
                return new Lookahead(bitSet);
            }
            return Lookahead.of(charLiteralElement.getType());
        }
        this.tool.panic("Character literal reference found in parser");
        return Lookahead.of(charLiteralElement.getType());
    }

    @Override // antlr.LLkGrammarAnalyzer
    public boolean deterministic(OneOrMoreBlock oneOrMoreBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("deterministic(...)+(");
            stringBuffer.append(oneOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        AlternativeBlock alternativeBlock = this.currentBlock;
        this.currentBlock = oneOrMoreBlock;
        boolean zDeterministic = deterministic((AlternativeBlock) oneOrMoreBlock);
        boolean zDeterministicImpliedPath = deterministicImpliedPath(oneOrMoreBlock);
        this.currentBlock = alternativeBlock;
        return zDeterministicImpliedPath && zDeterministic;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public boolean deterministic(ZeroOrMoreBlock zeroOrMoreBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("deterministic(...)*(");
            stringBuffer.append(zeroOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        AlternativeBlock alternativeBlock = this.currentBlock;
        this.currentBlock = zeroOrMoreBlock;
        boolean zDeterministic = deterministic((AlternativeBlock) zeroOrMoreBlock);
        boolean zDeterministicImpliedPath = deterministicImpliedPath(zeroOrMoreBlock);
        this.currentBlock = alternativeBlock;
        return zDeterministicImpliedPath && zDeterministic;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, CharRangeElement charRangeElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookCharRange(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(charRangeElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (i > 1) {
            return charRangeElement.next.look(i - 1);
        }
        BitSet bitSetOf = BitSet.of(charRangeElement.begin);
        for (int i2 = charRangeElement.begin + 1; i2 <= charRangeElement.end; i2++) {
            bitSetOf.add(i2);
        }
        return new Lookahead(bitSetOf);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, GrammarAtom grammarAtom) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("look(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(grammarAtom);
            stringBuffer.append("[");
            stringBuffer.append(grammarAtom.getType());
            stringBuffer.append("])");
            printStream.println(stringBuffer.toString());
        }
        if (this.lexicalAnalysis) {
            this.tool.panic("token reference found in lexer");
        }
        if (i > 1) {
            return grammarAtom.next.look(i - 1);
        }
        Lookahead lookaheadOf = Lookahead.of(grammarAtom.getType());
        if (grammarAtom.not) {
            lookaheadOf.fset.notInPlace(4, this.grammar.tokenManager.maxTokenType());
            removeCompetingPredictionSets(lookaheadOf.fset, grammarAtom);
        }
        return lookaheadOf;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, OneOrMoreBlock oneOrMoreBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("look+");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(oneOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        return look(i, (AlternativeBlock) oneOrMoreBlock);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, RuleBlock ruleBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookRuleBlk(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(ruleBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        return look(i, (AlternativeBlock) ruleBlock);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, RuleEndElement ruleEndElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookRuleBlockEnd(");
            stringBuffer.append(i);
            stringBuffer.append("); noFOLLOW=");
            stringBuffer.append(ruleEndElement.noFOLLOW);
            stringBuffer.append("; lock is ");
            stringBuffer.append(ruleEndElement.lock[i]);
            printStream.println(stringBuffer.toString());
        }
        if (ruleEndElement.noFOLLOW) {
            Lookahead lookahead = new Lookahead();
            lookahead.setEpsilon();
            lookahead.epsilonDepth = BitSet.of(i);
            return lookahead;
        }
        return FOLLOW(i, ruleEndElement);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, RuleRefElement ruleRefElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookRuleRef(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(ruleRefElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.getSymbol(ruleRefElement.targetRule);
        if (ruleSymbol != null && ruleSymbol.defined) {
            RuleEndElement ruleEndElement = ruleSymbol.getBlock().endNode;
            boolean z = ruleEndElement.noFOLLOW;
            ruleEndElement.noFOLLOW = true;
            Lookahead lookaheadLook = look(i, ruleRefElement.targetRule);
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("back from rule ref to ");
                stringBuffer2.append(ruleRefElement.targetRule);
                printStream2.println(stringBuffer2.toString());
            }
            ruleEndElement.noFOLLOW = z;
            if (lookaheadLook.cycle != null) {
                Tool tool = this.tool;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("infinite recursion to rule ");
                stringBuffer3.append(lookaheadLook.cycle);
                stringBuffer3.append(" from rule ");
                stringBuffer3.append(ruleRefElement.enclosingRuleName);
                tool.error(stringBuffer3.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
            }
            if (lookaheadLook.containsEpsilon()) {
                if (this.DEBUG_ANALYZER) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("rule ref to ");
                    stringBuffer4.append(ruleRefElement.targetRule);
                    stringBuffer4.append(" has eps, depth: ");
                    stringBuffer4.append(lookaheadLook.epsilonDepth);
                    printStream3.println(stringBuffer4.toString());
                }
                lookaheadLook.resetEpsilon();
                int[] array = lookaheadLook.epsilonDepth.toArray();
                lookaheadLook.epsilonDepth = null;
                for (int i2 : array) {
                    lookaheadLook.combineWith(ruleRefElement.next.look(i - (i - i2)));
                }
            }
            return lookaheadLook;
        }
        Tool tool2 = this.tool;
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("no definition of rule ");
        stringBuffer5.append(ruleRefElement.targetRule);
        tool2.error(stringBuffer5.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
        return new Lookahead();
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, StringLiteralElement stringLiteralElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookStringLiteral(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(stringLiteralElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (this.lexicalAnalysis) {
            if (i > stringLiteralElement.processedAtomText.length()) {
                return stringLiteralElement.next.look(i - stringLiteralElement.processedAtomText.length());
            }
            return Lookahead.of(stringLiteralElement.processedAtomText.charAt(i - 1));
        }
        if (i > 1) {
            return stringLiteralElement.next.look(i - 1);
        }
        Lookahead lookaheadOf = Lookahead.of(stringLiteralElement.getType());
        if (stringLiteralElement.not) {
            lookaheadOf.fset.notInPlace(4, this.grammar.tokenManager.maxTokenType());
        }
        return lookaheadOf;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, SynPredBlock synPredBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("look=>(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(synPredBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        return synPredBlock.next.look(i);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, TokenRangeElement tokenRangeElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookTokenRange(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(tokenRangeElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (i > 1) {
            return tokenRangeElement.next.look(i - 1);
        }
        BitSet bitSetOf = BitSet.of(tokenRangeElement.begin);
        for (int i2 = tokenRangeElement.begin + 1; i2 <= tokenRangeElement.end; i2++) {
            bitSetOf.add(i2);
        }
        return new Lookahead(bitSetOf);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, TreeElement treeElement) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("look(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(treeElement.root);
            stringBuffer.append("[");
            stringBuffer.append(treeElement.root.getType());
            stringBuffer.append("])");
            printStream.println(stringBuffer.toString());
        }
        if (i > 1) {
            return treeElement.next.look(i - 1);
        }
        GrammarAtom grammarAtom = treeElement.root;
        if (grammarAtom instanceof WildcardElement) {
            return grammarAtom.look(1);
        }
        Lookahead lookaheadOf = Lookahead.of(grammarAtom.getType());
        if (!treeElement.root.not) {
            return lookaheadOf;
        }
        lookaheadOf.fset.notInPlace(4, this.grammar.tokenManager.maxTokenType());
        return lookaheadOf;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, WildcardElement wildcardElement) {
        BitSet bitSet;
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("look(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(wildcardElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (i > 1) {
            return wildcardElement.next.look(i - 1);
        }
        if (this.lexicalAnalysis) {
            bitSet = (BitSet) ((LexerGrammar) this.grammar).charVocabulary.clone();
        } else {
            BitSet bitSet2 = new BitSet(1);
            bitSet2.notInPlace(4, this.grammar.tokenManager.maxTokenType());
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("look(");
                stringBuffer2.append(i);
                stringBuffer2.append(",");
                stringBuffer2.append(wildcardElement);
                stringBuffer2.append(") after not: ");
                stringBuffer2.append(bitSet2);
                printStream2.println(stringBuffer2.toString());
            }
            bitSet = bitSet2;
        }
        return new Lookahead(bitSet);
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, ZeroOrMoreBlock zeroOrMoreBlock) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("look*(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(zeroOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        Lookahead lookaheadLook = look(i, (AlternativeBlock) zeroOrMoreBlock);
        lookaheadLook.combineWith(zeroOrMoreBlock.next.look(i));
        return lookaheadLook;
    }

    @Override // antlr.LLkGrammarAnalyzer
    public Lookahead look(int i, String str) {
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookRuleName(");
            stringBuffer.append(i);
            stringBuffer.append(",");
            stringBuffer.append(str);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        RuleBlock block = ((RuleSymbol) this.grammar.getSymbol(str)).getBlock();
        boolean[] zArr = block.lock;
        if (zArr[i]) {
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("infinite recursion to rule ");
                stringBuffer2.append(block.getRuleName());
                printStream2.println(stringBuffer2.toString());
            }
            return new Lookahead(str);
        }
        if (block.cache[i] != null) {
            if (this.DEBUG_ANALYZER) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("found depth ");
                stringBuffer3.append(i);
                stringBuffer3.append(" result in FIRST ");
                stringBuffer3.append(str);
                stringBuffer3.append(" cache: ");
                stringBuffer3.append(block.cache[i].toString(",", this.charFormatter, this.grammar));
                printStream3.println(stringBuffer3.toString());
            }
            return (Lookahead) block.cache[i].clone();
        }
        zArr[i] = true;
        Lookahead lookaheadLook = look(i, block);
        block.lock[i] = false;
        block.cache[i] = (Lookahead) lookaheadLook.clone();
        if (this.DEBUG_ANALYZER) {
            PrintStream printStream4 = System.out;
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("saving depth ");
            stringBuffer4.append(i);
            stringBuffer4.append(" result in FIRST ");
            stringBuffer4.append(str);
            stringBuffer4.append(" cache: ");
            stringBuffer4.append(block.cache[i].toString(",", this.charFormatter, this.grammar));
            printStream4.println(stringBuffer4.toString());
        }
        return lookaheadLook;
    }
}
