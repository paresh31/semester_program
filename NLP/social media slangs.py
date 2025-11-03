lookup_dict = {'rt':'Retweet', 'dm':'direct message', "awsm" : "awesome", "luv" :"love", "...": " "}
def lookup_words(input_text):
    words = input_text.split()
    new_words = []
    for word in words:
        if word.lower() in lookup_dict:
            word = lookup_dict[word.lower()]
        new_words.append(word)
        new_text = " ".join(new_words)
    return new_text
Message = "RT this is a retweeted dm message tweet by Shivam Bansal"
print("Converted message : ",lookup_words(Message))
print(lookup_dict.keys())
print(lookup_dict.values())