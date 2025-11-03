# PCA Example with Iris Dataset

# Import libraries
import numpy as np
import pandas as pd
import matplotlib.pyplot as plt
from sklearn.datasets import load_iris
from sklearn.preprocessing import StandardScaler
from sklearn.decomposition import PCA

# Load the dataset
data = load_iris()
df = pd.DataFrame(data.data, columns=data.feature_names)
target = data.target

# Step 1: Standardize the data
scaler = StandardScaler()
scaled_data = scaler.fit_transform(df)

# Step 2: Apply PCA
pca = PCA(n_components=2)  # reduce to 2 principal components
pca_data = pca.fit_transform(scaled_data)

# Step 3: Create a DataFrame with the principal components
pca_df = pd.DataFrame(data=pca_data, columns=['PC1', 'PC2'])
pca_df['target'] = target

# Step 4: Visualize the PCA-transformed data
plt.figure(figsize=(8, 6))
colors = ['red', 'green', 'blue']
for i, target_name in enumerate(data.target_names):
    subset = pca_df[pca_df['target'] == i]
    plt.scatter(subset['PC1'], subset['PC2'], color=colors[i], label=target_name, alpha=0.6)

plt.xlabel('Principal Component 1')
plt.ylabel('Principal Component 2')
plt.title('PCA of Iris Dataset')
plt.legend()
plt.grid()
plt.show()

# Step 5: Print explained variance ratio
explained_variance = pca.explained_variance_ratio_
print(f"Explained variance by each principal component: {explained_variance}")
