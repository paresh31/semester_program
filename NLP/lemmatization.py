from nltk.stem import PorterStemmer
from nltk.stem import SnowballStemmer
import nltk
words=["walking","swimming","computer","computing","language","natural","education","easy","irrational","relation"]
Stemmed_ps=PorterStemmer()
Stemmed_words_ps=[Stemmed_ps.stem(word)for word in words]
print("Porter stemmed words : ",Stemmed_words_ps)
Stemmer_ss=SnowballStemmer("english")
Stemmed_words_ss=[Stemmer_ss.stem(word)for word in words]
print("Snowball Stemmed words : ",Stemmed_words_ss)
Sentence="I was wonder whwn I walk in Indian roads because everybody using computers to understand the language so they forget their mother language it is netural because people are edicted to computer it is irriting me."
token_words=nltk.word_tokenize(Sentence)
Stem_Sentence=[]
for word in token_words:
    Stem_Sentence.append(Stemmed_ps.stem(word))
print("the stemmed sentence is : ",Stem_Sentence)
